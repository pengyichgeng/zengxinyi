<template>
	<view class="da-dropdown-daterange-box">
		<view class="da-dropdown-daterange">
			<view class="da-dropdown-daterange--date" @click="showDate">
				{{dateValue.dateStart?dateValue.dateStart:'请选择日期'}}
			</view>
			<view class="da-dropdown-daterange--separate">至</view>
			<view class="da-dropdown-daterange--date" @click="showDateEnd">
				{{dateValue.dateEnd?dateValue.dateEnd:'请选择日期'}}
			</view>
		</view>
		<view class="da-dropdown-daterange-tags" v-if="dropdownItem.showQuick">
			<block v-for="(tag, tagi) in dateTagList" :key="tagi">
				<view class="da-dropdown-tag" :class="datetag=== tag.value ? 'is-actived' : ''"
					@click="handleTagDate(tag.value)">
					<text class="da-dropdown-tag--text">{{ tag.label }}</text>
				</view>
			</block>
		</view>
		<PartDropdownFooter :resetText="dropdownItem.resetText" :confirmText="dropdownItem.confirmText"
			@reset="handleReset()" @confirm="handleConfirm()"></PartDropdownFooter>
	</view>
</template>

<script>
	import {
		deepClone,
		getRangeDate
	} from '../utils'
	import PartDropdownFooter from './part-dropdown-footer.vue'

	export default {
		components: {
			PartDropdownFooter
		},
		props: {
			dropdownItem: {
				type: Object,
				default: null,
			},
			dropdownIndex: {
				type: Number,
			},
		},
		data() {
			return {
				show: false,
				daterange: null,
				datetag: '',
				dateTagList: [{
						value: '5',
						label: '本周'
					},
					{
						value: '6',
						label: '上周'
					},
					{
						value: '7',
						label: '本月'
					},
					{
						value: '8',
						label: '上月'
					},
					// { value: '-1', label: '昨日' },
					{
						value: '1',
						label: '近7天'
					},
					{
						value: '3',
						label: '近15天'
					},
					{
						value: '4',
						label: '近30天'
					},
				],
				dateValue: uni.getStorageSync('dateValue') ? uni.getStorageSync('dateValue') : {}
			}
		},
		watch: {
			dropdownItem: {
				// deep: true,
				immediate: true,
				handler: function(v) {
					this.initData(v)
				},
			},
		},
		created() {
			if (uni.getStorageSync('dateValue')) {
				this.datetag = ''
				uni.removeStorageSync('selectedDatetag')
			}
			const savedDatetag = uni.getStorageSync('selectedDatetag');
			if (savedDatetag) {
				this.datetag = savedDatetag;
			}
			console.log()
			uni.$once('dateValue', data => {
				this.dateValue = data
				this.datetag = ''
				uni.setStorageSync('dateValue', data)
			})
		},
		methods: {
			showDate() {
				uni.$emit('showDateChoose', true)
				console.log('22222222')
			},
			showDateEnd() {
				uni.$emit('showDateChoose', true)
				console.log('1111111111')
			},
			initData(dropdownItem, clearValue = false) {
				const item = deepClone(dropdownItem || null)
				if (clearValue === true) {
					// this.daterange = {
					// 	start: '',
					// 	end: '',
					// }
					this.dateValue = {}
					this.datetag = ''
				} else {
					// this.dateValue = {}
				}
			},
			handleStartDate(item) {
				this.daterange.start = item.detail.value
				this.daterange.end = ''
				this.datetag = ''
			},
			handleEndDate(item) {
				if (!this.daterange?.start) {
					return
				}
				this.daterange.end = item.detail.value
				this.datetag = ''
			},
			handleTagDate(code) {
				this.dateValue = {}
				uni.removeStorageSync('dateValue')
				this.daterange = getRangeDate(code)
				this.datetag = code
				uni.setStorageSync('selectedDatetag', this.datetag)
				console.log(this.datetag, 'this.datetag')
			},
			handleReset() {
				this.initData(this.dropdownItem, true)
			},
			handleConfirm() {
				console.log(this.datetag, 'this.datetag')
				if (this.dropdownItem?.prop) {
					const res = {
						[this.dropdownItem.prop]: deepClone(this.daterange)
					}
					this.$emit('success', res, this.daterange, this.dropdownIndex, this.datetag)
				} else {
					console.error(`菜单项${this.dropdownItem.title}未定义prop，返回内容失败`)
				}
			},
		},
	}
</script>

<style lang="scss" scoped>
	/* 日期范围 */
	.da-dropdown-daterange {
		display: flex;
		align-items: center;
		margin: 24rpx;
		background-color: #f5f5f5;
		border-radius: 999rpx;

		&--date {
			flex-grow: 1;
			height: 66rpx;
			padding: 0 24rpx;
			font-size: 26rpx;
			line-height: 66rpx;
			color: var(--dropdown-text-color);
			text-align: center;
			border-radius: 4rpx;

			&.is-actived {
				color: var(--dropdown-theme-color);

			}
		}

		&--separate {
			flex-shrink: 0;
			padding: 0 20rpx;
		}

		&-tags {
			display: flex;
			flex-wrap: wrap;
			justify-content: flex-start;
			padding: 0 24rpx;
		}
	}

	.da-dropdown-tag {
		position: relative;
		display: flex;
		align-items: center;
		justify-content: center;
		padding: 20rpx 40rpx;
		margin-right: 20rpx;
		margin-bottom: 20rpx;
		overflow: hidden;
		font-size: 28rpx;
		color: var(--dropdown-text-color);
		background-color: #f5f5f5;
		border-radius: 999rpx;

		&--text {
			position: relative;
			z-index: 1;
		}

		&.is-actived {
			color: var(--dropdown-theme-color);
			// background-color: #fff;

			&::after {
				position: absolute;
				top: 0;
				right: 0;
				bottom: 0;
				left: 0;
				z-index: 0;
				content: '';
				background-color: #FFE60F !important;
				// opacity: 0.05;
			}
		}
	}
</style>