
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">
              <h5 class="card-title">Disputes</h5>
              
              <div>
                <base-button class="btn btn-primary" @click="modalDisputes = true">Add</base-button>
                <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalDisputes">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Dispute</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="DisputeId" type="text" placeholder="Enter DisputeId" v-model="disputeToAdd.disputeId"></base-input>
  <base-input label="DisputeReason" type="text" placeholder="Enter DisputeReason" v-model="disputeToAdd.disputeReason"></base-input>
  <base-input label="DisputeDate" type="text" placeholder="Enter DisputeDate" v-model="disputeToAdd.disputeDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
          <div>
            <span class="table-title">Disputes</span>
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
            <a-table :columns="columnsBound" :data-source="disputes" :row-key="record => record.DisputeId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

              <template slot="disputeId" slot-scope="dataIndex">
                <router-link  :to="`/dispute/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <DisputePictureView :disputes="disputes" />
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
import DisputeService from "../services/DisputeService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import DisputePictureView from './DisputePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";

const disputesColumns = [
  "disputeId",
  "disputeId"
]

export default {
  props: {
    disputes: {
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
    DisputePictureView
  },

  data() {
    return {
      modalDisputes: false,
        isTableView: true,

      columns: [
        {
          title: 'Dispute Id',
  dataIndex: 'disputeId',
          visible: true,
          scopedSlots: { customRender: 'disputeId' },
          sorter: true
        },
        {
          title: 'Dispute Reason',
  dataIndex: 'disputeReason',
          visible: true,
          scopedSlots: { customRender: 'disputeReason' },
          sorter: true
        },
        {
          title: 'Dispute Date',
  dataIndex: 'disputeDate',
          visible: true,
          scopedSlots: { customRender: 'disputeDate' },
          sorter: true
        },
      ],
      pagination: {
        current: 1,
        pageSize: 10,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} disputes`,
      },

      disputes: [],
      disputeToAdd: {},

      disputesTable: {
        columns: [...disputesColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'disputeId',           // Column to sort by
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
      this.$root.$emit('searchQueryForDisputesChanged', this.searchQuery);
    },
    onSearch(value) {
      console.log(value);
      this.searchQuery = value;
    },

    async renderDisputesTable() {
      this.searchLoading = true;
      this.searchLoading = false;
      
      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;
      
      let disputesTableData = [];
      for (let i = 0; i < this.disputes.length; i++) {
        disputesTableData.push({
          id: i,
          disputeId: this.disputes[i].disputeId,
          disputeId: this.disputes[i].disputeId,
        });
      }
      this.searchLoading = false;
    },

    async emitPageRequest() {
      this.$emit('get-all-disputes', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
    },

    async handleAddSubmitted() {
      this.modalDisputes = false;

      const currentDate = new Date().getTime();
      this.disputeToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.disputeToAdd);
      console.log(jsonData);
      
      const res = await DisputeService.addDispute(jsonData);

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
    this.renderDisputesTable();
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

.dispute-link {
  color: #11ba81;
}
</style>
