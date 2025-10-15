
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">
              <h5 class="card-title">Return Requests</h5>
              
              <div>
                <base-button class="btn btn-primary" @click="modalReturnRequests = true">Add</base-button>
                <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalReturnRequests">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add ReturnRequest</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ReturnRequestId" type="text" placeholder="Enter ReturnRequestId" v-model="returnRequestToAdd.returnRequestId"></base-input>
  <base-input label="Reason" type="text" placeholder="Enter Reason" v-model="returnRequestToAdd.reason"></base-input>
  <base-input label="RequestDate" type="text" placeholder="Enter RequestDate" v-model="returnRequestToAdd.requestDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
          <div>
            <span class="table-title">ReturnRequests</span>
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
            <a-table :columns="columnsBound" :data-source="returnRequests" :row-key="record => record.ReturnRequestId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

              <template slot="returnRequestId" slot-scope="dataIndex">
                <router-link  :to="`/returnRequest/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <ReturnRequestPictureView :returnRequests="returnRequests" />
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
import ReturnRequestService from "../services/ReturnRequestService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ReturnRequestPictureView from './ReturnRequestPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";

const returnRequestsColumns = [
  "returnRequestId",
  "returnRequestId"
]

export default {
  props: {
    returnRequests: {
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
    ReturnRequestPictureView
  },

  data() {
    return {
      modalReturnRequests: false,
        isTableView: true,

      columns: [
        {
          title: 'Return Request Id',
  dataIndex: 'returnRequestId',
          visible: true,
          scopedSlots: { customRender: 'returnRequestId' },
          sorter: true
        },
        {
          title: 'Reason',
  dataIndex: 'reason',
          visible: true,
          scopedSlots: { customRender: 'reason' },
          sorter: true
        },
        {
          title: 'Request Date',
  dataIndex: 'requestDate',
          visible: true,
          scopedSlots: { customRender: 'requestDate' },
          sorter: true
        },
      ],
      pagination: {
        current: 1,
        pageSize: 10,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} returnRequests`,
      },

      returnRequests: [],
      returnRequestToAdd: {},

      returnRequestsTable: {
        columns: [...returnRequestsColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'returnRequestId',           // Column to sort by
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
      this.$root.$emit('searchQueryForReturnRequestsChanged', this.searchQuery);
    },
    onSearch(value) {
      console.log(value);
      this.searchQuery = value;
    },

    async renderReturnRequestsTable() {
      this.searchLoading = true;
      this.searchLoading = false;
      
      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;
      
      let returnRequestsTableData = [];
      for (let i = 0; i < this.returnRequests.length; i++) {
        returnRequestsTableData.push({
          id: i,
          returnRequestId: this.returnRequests[i].returnRequestId,
          returnRequestId: this.returnRequests[i].returnRequestId,
        });
      }
      this.searchLoading = false;
    },

    async emitPageRequest() {
      this.$emit('get-all-return-requests', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
    },

    async handleAddSubmitted() {
      this.modalReturnRequests = false;

      const currentDate = new Date().getTime();
      this.returnRequestToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.returnRequestToAdd);
      console.log(jsonData);
      
      const res = await ReturnRequestService.addReturnRequest(jsonData);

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
    this.renderReturnRequestsTable();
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

.returnRequest-link {
  color: #11ba81;
}
</style>
