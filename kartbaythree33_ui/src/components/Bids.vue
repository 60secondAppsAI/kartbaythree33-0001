
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">
              <h5 class="card-title">Bids</h5>
              
              <div>
                <base-button class="btn btn-primary" @click="modalBids = true">Add</base-button>
                <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalBids">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Bid</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="BidId" type="text" placeholder="Enter BidId" v-model="bidToAdd.bidId"></base-input>
  <base-input label="BidAmount" type="text" placeholder="Enter BidAmount" v-model="bidToAdd.bidAmount"></base-input>
  <base-input label="BidDate" type="text" placeholder="Enter BidDate" v-model="bidToAdd.bidDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
          <div>
            <span class="table-title">Bids</span>
            <span>({{this.totalElements}})</span>
            <span><a-pagination
              :current="pagination.current"
              :total="pagination.total"
              :pageSize="pagination.pageSize"
              @change="onTableChange"
              show-size-changer
              :pageSizeOptions="['5','10', '20', '30', '40']"
              @showSizeChange="handleSizeChange"
            /></span>
          </div>
          <div class="toggle-view">
            <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
          </div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="bids" :row-key="record => record.BidId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

              <template slot="bidId" slot-scope="dataIndex">
                <router-link  :to="`/bid/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
              </template>



             <template slot="lastModified" slot-scope="dataIndex">
                {{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
                {{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
                {{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
                {{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <BidPictureView :bids="bids" />
          </div>

        </card>
      </div>
    </div>
  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import BidService from "../services/BidService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import BidPictureView from './BidPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";

const bidsColumns = [
  "bidId",
  "bidId"
]

export default {
  props: {
    bids: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,
    Pagination,
    BidPictureView
  },

  data() {
    return {
      modalBids: false,
        isTableView: true,

      columns: [
        {
          title: 'Bid Id',
  dataIndex: 'bidId',
          visible: true,
          scopedSlots: { customRender: 'bidId' },
          sorter: true
        },
        {
          title: 'Bid Amount',
  dataIndex: 'bidAmount',
          visible: true,
          scopedSlots: { customRender: 'bidAmount' },
          sorter: true
        },
        {
          title: 'Bid Date',
  dataIndex: 'bidDate',
          visible: true,
          scopedSlots: { customRender: 'bidDate' },
          sorter: true
        },
      ],
      pagination: {
        current: 1,
        pageSize: 10,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} bids`,
      },

      bids: [],
      bidToAdd: {},

      bidsTable: {
        columns: [...bidsColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'bidId',           // Column to sort by
      sortOrder: 'desc',     // Sort order (asc or desc)
      searchQuery: '',      // Search query
      searchLoading: false, // Initialize searchLoading property

      requestPageSize: null,
      requestPage: null,
    };
  },

  watch: {
    searchQuery: {
      handler: "handleSearchQueryChanged",
      immediate: true,
    },
    page(newPage) {
      this.pagination.current = newPage;
    },
    totalElements(newTotal) {
      this.pagination.total = newTotal;
    },
    pageSize(newSize) {
      this.pagination.pageSize = newSize;
    },
  },

  methods: {
    formatDate,
    formatTime,
    formatCurrency,
    onTableChange,
    handleSizeChange,
    toggleView,
    initializeColumns,
  
    handleSearchQueryChanged() {
      console.log("handleSearchQueryChanged CALLED FROM @search")
      this.$root.$emit('searchQueryForBidsChanged', this.searchQuery);
    },
    onSearch(value) {
      console.log(value);
      this.searchQuery = value;
    },

    async renderBidsTable() {
      this.searchLoading = true;
      this.searchLoading = false;
      
      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;
      
      let bidsTableData = [];
      for (let i = 0; i < this.bids.length; i++) {
        bidsTableData.push({
          id: i,
          bidId: this.bids[i].bidId,
          bidId: this.bids[i].bidId,
        });
      }
      this.searchLoading = false;
    },

    async emitPageRequest() {
      this.$emit('get-all-bids', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
    },

    async handleAddSubmitted() {
      this.modalBids = false;

      const currentDate = new Date().getTime();
      this.bidToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.bidToAdd);
      console.log(jsonData);
      
      const res = await BidService.addBid(jsonData);

      if (res.status === 200) {
        this.$notify({
          component: NotificationTemplate,
          icon: "tim-icons icon-bell-55",
          type: "success",
          timeout: 3000,
        });
      }
    },
  },
  computed: {
    columnsBound() {
      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
    }
  },
  mounted() {
    this.initializeColumns();
    this.renderBidsTable();
  }
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
  text-align: center;
}
.ant-table-thead th span {
  text-align: center;
  width: 100%
}
.ant-table-fixed td span {
  text-align: center;
}

.table-title {
  font-size: 1.75rem;
  font-weight: bold;
  font-style: italic;
  color: rgb(52, 152, 219); 
  text-align: left;
  padding: 0px 15px;
}

.bid-link {
  color: #11ba81;
}
</style>
