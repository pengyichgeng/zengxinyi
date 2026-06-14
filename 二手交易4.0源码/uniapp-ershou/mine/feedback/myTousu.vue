<template>
	<view class="bonus-main">
		<!-- <u-tabs :list="list" :is-scroll="false" lineColor="#FFE60F" :current="current" @change="change"></u-tabs> -->
		<view class="list-item" v-if="matchdata.length>0" :show-arrow="false" v-for="(item, index) in matchdata"
			:key="index">
			<view class="list-item-wrap">
				<view v-if="item.image">
					<image v-for="(imgs,indexs) in item.image" :key="indexs" :src="imgs"
						:class="item.image.length>1?'img2':'img1'" @click="saveImg(item.image,indexs)">
					</image>
					<!-- <img :src="item.image" style="width: 100%;height: 400rpx;"> -->
				</view>
				<view style="padding: 20rpx 30rpx;">
					<view class="list-title">举报内容：{{ item.content }}</view>
					<view class="list-title" style="margin-top: 10upx;">被举报人：{{ item.byUserName }}</view>
					<view style="display: flex;justify-content: space-between;margin-top: 10rpx;">
						<view>
							<text>举报时间：{{ item.createAt }}</text>
						</view>
					</view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.status==0">状态：待处理
					</view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.status==4">状态：已处理
					</view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.status==1">状态：已驳回
					</view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.status==2">状态：已封号
					</view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.status==3">状态：已删除 </view>
					<view class="list-title" style="margin-top: 10upx;" v-if="item.auditContent">
						处理结果：{{ item.auditContent }}</view>
					<!-- <view class="list-title" style="margin-top: 10upx;" v-if="item.status==4">
							处理内容：{{ item.auditContent }}</view> -->
				</view>
			</view>
		</view>
		<!-- 加载更多提示 -->
		<!-- <view class="s-col is-col-24" v-if="matchdata.length > 0">
			<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
		</view> -->
		<!-- 加载更多提示 -->
		<empty v-if="matchdata.length === 0" des="暂无数据" show="false"></empty>
	</view>
</template>

<script>
	export default {
		data() {

			return {
				list: [{
						name: '服务举报',
						id: 4
					}, {
						name: '店铺举报',
						id: 5
					},
					{
						name: '用户举报',
						id: 7
					}
				],
				current: 0,

				page: 1,
				limit: 5,
				userId: '',
				type: 3,
				loadingType: 0,
				scrollTop: false,
				matchdata: [],
				contentText: {
					contentdown: '上拉显示更多',
					contentrefresh: '正在加载...',
					contentnomore: '没有更多数据了'
				}
			};
		},
		onLoad() {
			this.mymatch()
		},
		methods: {
			change(e) {
				console.log(e, '0000000')
				this.current = e.index
				this.page = 1
				this.mymatch()
			},
			mymatch() {
				this.loadingType = 1;
				uni.showLoading({
					title: '加载中...'
				});
				let userId = this.$queue.getData("userId");
				console.log(this.current, "this.current")
				console.log(this.list, "this.list")
				let state = this.list[this.current].id
				let data = {
					page: this.page,
					limit: this.limit,
					// state: state
				}
				this.$Request.getT('/app/message/getUserMessageInfoList', data).then(res => {
					if (res.code === 0) {
						if (this.page === 1) {
							this.matchdata = [];
						}

						res.data.records.forEach(d => {
							if (d.image) {
								d.image = d.image.split(',');

							}
							this.matchdata.push(d);

						});
						if (res.data.records.length === this.limit) {
							this.loadingType = 0
						} else {
							this.loadingType = 3
						}
						uni.hideLoading()
					} else {
						this.loadingType = 2;
						uni.hideLoading();
					}
				})

			},
			// 删除
			disposeDelete(item) {
				uni.showModal({
					title: '删除提醒',
					content: '确定要删除此条信息？',
					success: e => {
						if (e.confirm) {
							this.$Request.getT(`/userReport/delete?id=${item.id}`).then(res => {
								if (res.status === 0) {
									this.$queue.showToast('删除成功');
									this.page = 1
									this.matchdata = [];
									this.mymatch()
								}
							});
						}
					}
				});
			}, // 查看图片
			saveImg(imgs, index) {
				let that = this;
				let imgArr = imgs
				// imgArr.push(imgs);
				// //预览图片
				uni.previewImage({
					urls: imgArr,
					current: imgArr[index]
				});
			},
		},
		onReachBottom: function() {
			this.page = this.page + 1;
			this.mymatch(this.tabIndex);
		}
	};
</script>

<style>
	page {
		background-color: #F5F5F5;
	}

	.list-item {
		background-color: #FFFFFF;
		border-radius: 16rpx;
		margin: 20rpx 20rpx 20rpx 20rpx;
	}

	.img1 {
		width: 100%;
		height: 400rpx;
	}

	.img2 {
		width: 210rpx;
		height: 210rpx;
		margin-top: 15rpx;
		margin-right: 5rpx;
		margin-left: 15rpx;
	}
</style>