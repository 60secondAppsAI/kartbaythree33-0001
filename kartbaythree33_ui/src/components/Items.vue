
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">
              <h5 class="card-title">Items</h5>
              
              <div>
                <base-button class="btn btn-primary" @click="modalItems = true">Add</base-button>
                <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalItems">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Item</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="ItemId" type="text" placeholder="Enter ItemId" v-model="itemToAdd.itemId"></base-input>
  <base-input label="ItemName" type="text" placeholder="Enter ItemName" v-model="itemToAdd.itemName"></base-input>
  <base-input label="Description" type="text" placeholder="Enter Description" v-model="itemToAdd.description"></base-input>
  <base-input label="Price" type="text" placeholder="Enter Price" v-model="itemToAdd.price"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
          <div>
            <span class="table-title">Items</span>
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
            <a-table :columns="columnsBound" :data-source="items" :row-key="record => record.ItemId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

              <template slot="itemId" slot-scope="dataIndex">
                <router-link  :to="`/item/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <ItemPictureView :items="items" />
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
import ItemService from "../services/ItemService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import ItemPictureView from './ItemPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";

const itemsColumns = [
  "itemId",
  "itemId"
]

export default {
  props: {
    items: {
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
    ItemPictureView
  },

  data() {
    return {
      modalItems: false,
        isTableView: true,

      columns: [
        {
          title: 'Item Id',
  dataIndex: 'itemId',
          visible: true,
          scopedSlots: { customRender: 'itemId' },
          sorter: true
        },
        {
          title: 'Item Name',
  dataIndex: 'itemName',
          visible: true,
          scopedSlots: { customRender: 'itemName' },
          sorter: true
        },
        {
          title: 'Description',
  dataIndex: 'description',
          visible: true,
          scopedSlots: { customRender: 'description' },
          sorter: true
        },
        {
          title: 'Price',
  dataIndex: 'price',
          visible: true,
          scopedSlots: { customRender: 'price' },
          sorter: true
        },
      ],
      pagination: {
        current: 1,
        pageSize: 10,
        total: 0,
        showSizeChanger: true,
        showQuickJumper: true,
        showTotal: (total) => `Total ${total} items`,
      },

      items: [],
      itemToAdd: {},

      itemsTable: {
        columns: [...itemsColumns],
        data: [],
      },

      // New properties for sorting and searching
      sortBy: 'itemId',           // Column to sort by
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
      this.$root.$emit('searchQueryForItemsChanged', this.searchQuery);
    },
    onSearch(value) {
      console.log(value);
      this.searchQuery = value;
    },

    async renderItemsTable() {
      this.searchLoading = true;
      this.searchLoading = false;
      
      this.pagination.total = this.totalElements;
      this.pagination.current = this.page;
      
      let itemsTableData = [];
      for (let i = 0; i < this.items.length; i++) {
        itemsTableData.push({
          id: i,
          itemId: this.items[i].itemId,
          itemId: this.items[i].itemId,
        });
      }
      this.searchLoading = false;
    },

    async emitPageRequest() {
      this.$emit('get-all-items', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
    },

    async handleAddSubmitted() {
      this.modalItems = false;

      const currentDate = new Date().getTime();
      this.itemToAdd.created = currentDate;

      const jsonData = JSON.stringify(this.itemToAdd);
      console.log(jsonData);
      
      const res = await ItemService.addItem(jsonData);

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
    this.renderItemsTable();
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

.item-link {
  color: #11ba81;
}
</style>
