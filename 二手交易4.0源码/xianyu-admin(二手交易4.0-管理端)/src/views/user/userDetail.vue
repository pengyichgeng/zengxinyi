<template>
	<div>
		<div style="display: inline-block;font-size:18px;margin-bottom: 15px;">
			<a href="#" @click="prev" style="text-decoration:none;font-size: 14px;">
				<icon-svg name="jiantou" style="width: 1.2em;height: 1.2em;position: relative;top: 0.3em;"></icon-svg>
				返回
			</a>
			<span style="display: inline-block;margin: 0 15px;color: #D9D9D9;">|</span>
			<span>用户详情</span>
		</div>
		<el-tabs v-model="activeName" @tab-click="handleClick">
			<el-tab-pane label="用户详情" name="first">
				<div class="detailtabel">
					<div class="table_main">
						<table>
							<tbody>
								<tr>
									<th>邀请人邀请码</th>
									<td>
										{{ tableData.inviterCode }}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>金币</th>
									<td style="color: rgb(245, 108, 108)">
										{{ tableData.totalGold ? `${tableData.totalGold}` : '0' }}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="rechargenone(2)">修改</el-button>
									</td>
									<th>零钱</th>
									<td class="border-rt" style="color: rgb(245, 108, 108)">{{tableData.balance?tableData.balance:'0元'}}
									<el-button size="mini" :disabled="!isAuth('userList:updateQb')"
										style="color: #4f9dec;background: #fff;border: none;"
										@click="rechargenone(3)">修改</el-button></td>
									
								</tr>
								<tr>
									<th>邀请码</th>
									<td>
										{{ tableData.invitationCode }}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;" :disabled="!isAuth('userList:update')"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>直属佣金比例</th>
									<td>{{ tableData.divideScale ? `${tableData.divideScale}` : '0' }}
									<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
										@click="ageChangeYj(tableData.divideScale,4)">修改</el-button>
									</td>
									<th>非直属佣金比例</th>
									<td class="border-rt">{{ tableData.divideTwoScale ? tableData.divideTwoScale : '0' }}
									<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
										@click="ageChangeYj(tableData.divideTwoScale,5)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>创建时间</th>
									<td>{{ tableData.createTime }}</td>
									<th>收款二维码</th>
									<td>
										<div v-if="tableData.wxImg == null || tableData.wxImg == ''">
											暂无收款二维码
										</div>
										<div v-else style="display:flex;flex-wrap: wrap;">
											<div style="margin: 2px;">
												<el-popover placement="top-start" title="" trigger="hover">
													<img style="width: 50px; height: 50px" :src="tableData.wxImg" alt=""
														slot="reference">
													<img style="width: 300px; height: 300px" :src="tableData.wxImg"
														alt="">
												</el-popover>
											</div>
										</div>
									</td>
									<th>图像</th>
									<td class="border-rt">
										<img v-if="tableData.avatar==null" src="~@/assets/img/avatar.png" alt=""
											width="80" height="80">
										<img v-else :src="tableData.avatar" width="80" height="80" />
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>微信名称</th>
									<td>
										{{ tableData.userName }}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>手机号</th>
									<td>
										{{ tableData.phone ? tableData.phone : '未绑定' }}
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="ageChangeU(tableData)">修改</el-button>
									</td>
									<th>支付宝姓名</th>
									<td class="border-rt">{{ tableData.zhiFuBaoName ? tableData.zhiFuBaoName : '未绑定' }}
									</td>
								</tr>
								<tr>
									<th>openId</th>
									<td>
										{{ tableData.openId ? tableData.openId : '未绑定' }}
									</td>
									
									<th>支付宝账号</th>
									<td>{{ tableData.zhiFuBao ? tableData.zhiFuBao : '未绑定' }}</td>
									<th>用户状态</th>
									<td class=" border-rt">
										<span v-if="tableData.status == 1 ">正常</span>
										<span v-if="tableData.status == 2 " style="color: #f56c6c;">禁用</span>
										<el-button size="mini" :disabled="!isAuth('userList:updateStatus')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="stateChange(tableData.userId)">更改状态</el-button>
									</td>
								</tr>
								<tr>
									<th>是否实名</th>
									<td>
										<span v-if="tableData.isAuth==1">已实名</span>
										<span v-else-if="tableData.isAuth==2">审核未通过</span>
										<span v-else>未实名</span>
									</td>
									<th>性别</th>
									<td>
										<span v-if="tableData.sex==0">未设置</span>
										<span v-if="tableData.sex==1">男</span>
										<span v-if="tableData.sex==2">女</span>
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="sexChange(tableData.userId,tableData.sex)">修改</el-button>
									</td>
									<th>年龄</th>
									<td class="border-rt">
										<span v-if="tableData.age">{{tableData.age}}</span>
										<span v-else>未设置</span>
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="ageChange(tableData.userId,tableData.age)">修改</el-button>
									</td>
								</tr>
								<tr>
									<th>自动回复</th>
									<td>
										<span>{{tableData.msg?tableData.msg:'暂无'}}</span>
										<el-button size="mini" style="color: #4f9dec;background: #fff;border: none;"  :disabled="!isAuth('userList:update')"
											@click="msgChange(tableData.userId,tableData.msg)">修改</el-button>
									</td>
									<th>信用分</th>
									<td>
										{{ tableData.creditScore ? `${tableData.creditScore}` : '0' }}
										<el-button size="mini" :disabled="!isAuth('userList:updatejf')"
											style="color: #4f9dec;background: #fff;border: none;"
											@click="rechargenone(1)">修改</el-button>
									</td>
									<th>渠道来源</th>
									<td class="border-rt">
										{{tableData.platform}}
									</td>
									<!-- <th>是否是会员</th>
									<td>
										<span v-if="tableData.isVip==1">是</span>
										<span v-else>否</span>
									</td>
									<th>会员到期时间</th>
									<td class="border-rt">
										{{tableData.vipEndTime}}
									</td> -->
								</tr>
								<tr>
									<th class="border-bt"></th>
									<td class="border-bt">
										
									</td>
									<th class="border-bt"></th>
									<td class="border-bt">
										
									</td>
									<th class="border-bt"></th>
									<td class="border-bt border-rt">
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="实名信息" name="firstSm" v-if="tableData.isAuth==1||tableData.isAuth==2">
				<div class="detailtabel">
					<div class="table_main">
						<table>
							<tbody>
								<tr>
									<th>实名编号</th>
									<td>{{ tableDataSm.id }}</td>
									<th>身份证正面</th>
									<td>
										<div v-if="tableDataSm.idCardFront == null || tableDataSm.idCardFront == ''">
											暂无图片
										</div>
										<div v-else style="display:flex;flex-wrap: wrap;">
											<div style="margin: 2px;">
												<el-popover placement="top-start" title="" trigger="hover">
													<img style="width: 50px; height: 50px" :src="tableDataSm.idCardFront" alt=""
														slot="reference">
													<img style="width: 300px; height: auto" :src="tableDataSm.idCardFront"
														alt="">
												</el-popover>
											</div>
										</div>
									</td>
									<th>身份证反面</th>
									<td class="border-rt">
										<div style="margin: 2px;">
											<el-popover placement="top-start" title="" trigger="hover">
												<img style="width: 50px; height: 50px" :src="tableDataSm.idCardVerso" alt=""
													slot="reference">
												<img style="width: 300px; height: auto" :src="tableDataSm.idCardVerso"
													alt="">
											</el-popover>
										</div>
										
									</td>
								</tr>
								<tr>
									<th>真实姓名</th>
									<td>
										{{ tableDataSm.realName }}
										
									</td>
									<th>手机号</th>
									<td>
										{{ tableDataSm.phone ? tableDataSm.phone : '未绑定' }}
										
									</td>
									<th>支付宝姓名</th>
									<td class="border-rt">{{ tableDataSm.zhiFuBaoName ? tableDataSm.zhiFuBaoName : '未绑定' }}
									</td>
								</tr>
								<tr>
									<th>认证手机号</th>
									<td>
										{{ tableDataSm.phone ? tableDataSm.phone : '未绑定' }}
									</td>
									
									<th>身份证号</th>
									<td>{{ tableDataSm.idNumber ? tableDataSm.idNumber : '未绑定' }}</td>
									<th>审核原因</th>
									<td class=" border-rt">
										<span>{{tableDataSm.remark}}</span>
										<span v-if="tableDataSm.status == 2 " style="color: #f56c6c;">禁用</span>
										
									</td>
								</tr>
								<tr>
									<th>审核状态</th>
									<td>
										<span v-if="tableDataSm.status==0">待审核</span>
										<span v-else-if="tableDataSm.status==1">已实名</span>
										<span v-else-if="tableDataSm.status==2">审核未通过</span>
									</td>
									<th>创建时间</th>
									<td>
										<span>{{tableDataSm.createTime}}</span>
										
									</td>
									<th>修改时间</th>
									<td class="border-rt">
									<span>{{tableDataSm.auditTime}}</span>
									</td>
								</tr>
								<tr>
									<th class="border-bt"></th>
									<td class="border-bt">
									</td>
									<th class="border-bt"></th>
									<td class="border-bt">
									</td>
									<th class="border-bt"></th>
									<td class="border-bt border-rt">
									</td>
								</tr>
							</tbody>
						</table>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="提现记录" name="sixth">
				<el-table v-loading="tableDataLoading" :data="withdrawData.list">
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="zhifubao" label="支付宝账号">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;"
								@click="updates(scope.row.userId)">{{scope.row.zhifubao ? scope.row.zhifubao : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhifubaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : 'null'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="classify" label="提现方式" width="100">
						<template slot-scope="scope">
							<span v-if="scope.row.classify == 1">支付宝</span>
							<span v-if="scope.row.classify == 2">微信小程序</span>
							<span v-if="scope.row.classify == 3">微信公众号</span>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="提现金额" width="100">
					</el-table-column>
					<el-table-column prop="state" label="状态" width="100" fixed="right">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待转账</span>
							<span v-if="scope.row.state == 1">已转账</span>
							<span v-if="scope.row.state == -1">已退款</span>
						</template>
					</el-table-column>
					<el-table-column prop="refund" label="退款原因" width="220">
					</el-table-column>
					<el-table-column prop="createAt" label="申请时间" width="170">
					</el-table-column>
					<el-table-column prop="outAt" label="转账/退款时间" width="180">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeTx" @current-change="handleCurrentChangeTx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="withdrawData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="钱包明细" name="eighth">
				<el-table v-loading="tableDataLoading" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeQbmx" @current-change="handleCurrentChangeQbmx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="walletData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="支付明细" name="seventh">
				<div style="display: inline-block;">
					<span>开始时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="startTime" align="right"
						type="date" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
					</el-date-picker>&nbsp;&nbsp;&nbsp;
					<span>截止时间：</span>
					<el-date-picker style="width: 160px;margin-left: 10px;" v-model="endTime" align="right" type="date"
						format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
					</el-date-picker>
					<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="timeDate2">
						查询</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="rechargeData.list">
					<el-table-column prop="id" label="编号" width="50"></el-table-column>
					<el-table-column prop="orderId" label="支付订单号" width="200"></el-table-column>
					<el-table-column prop="money" label="支付金额"></el-table-column>
					<!-- <el-table-column prop="userId" label="会员编号"></el-table-column> -->
					<el-table-column label="分类">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 1">app微信</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 2">微信公众号</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 3">微信小程序</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.classify == 4">支付宝</span>
						</template>
					</el-table-column>
					<el-table-column label="状态">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 0">待支付</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 1">支付成功</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.state == 2">支付失败</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="payTime" label="支付时间" width="170">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeCzmx" @current-change="handleCurrentChangeCzmx"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.totalCount">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="信用分明细" name="eighthXyf">
				<el-table v-loading="tableDataLoading" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="title" label="标题"></el-table-column>
					<el-table-column prop="content" label="内容"></el-table-column>
					<!-- <el-table-column prop="money" label="金额" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.type==2">- {{ scope.row.money }}</span>
							<span style="color: #006600;" v-if="scope.row.type==1">+ {{ scope.row.money }}</span>
						</template>
					</el-table-column> -->
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeXyf" @current-change="handleCurrentChangeXyf"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="walletData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="金币明细" name="eighthjinbi">
				<el-table v-loading="tableDataLoading" :data="walletData.records">
					<el-table-column prop="id" label="编号" width="100"></el-table-column>
					<el-table-column prop="remark" label="内容"></el-table-column>
					<el-table-column prop="goldCoins" label="数量" width="100">
						<template slot-scope="scope">
							<span style="color: #f56c6c;" v-if="scope.row.goldChange==2">- {{ scope.row.goldCoins }}</span>
							<span style="color: #006600;" v-if="scope.row.goldChange==1">+ {{ scope.row.goldCoins }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeJb" @current-change="handleCurrentChangeJb"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="walletData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="消息推送" name="tenth">
				<div style="float: right;margin-right:2%;">
					<el-button style='margin: 10px 0;' size="mini" type="primary" icon="document" @click="magNotice">
						消息推送
					</el-button>
				</div>
				<el-table v-loading="tableDataLoading" :data="userData.content">
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户名称">
					</el-table-column>
					<el-table-column prop="title" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容" width="280">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="userData.totalElements">
					</el-pagination>
				</div>
				<el-dialog title="消息推送" :visible.sync="dialogFormVisible" center>
					<div style="margin-bottom: 10px;">
						<span style="width: 200px;display: inline-block;text-align: right;">消息标题：</span>
						<el-input style="width: 50%;" v-model="title" placeholder="请输入消息标题"></el-input>
					</div>
					<div style="margin-bottom: 10px;">
						<span
							style="width: 200px;display: inline-block;text-align: right;position: relative;top: -65px;">消息内容：</span>
						<el-input style="width: 50%;" type="textarea" rows="4" v-model="content" placeholder="请输入消息内容">
						</el-input>
					</div>
					<div slot="footer" class="dialog-footer">
						<el-button @click="dialogFormVisible = false">取 消</el-button>
						<el-button type="primary" @click="magNoticeTo()">确 定</el-button>
					</div>
				</el-dialog>
			</el-tab-pane> -->
			<el-tab-pane label="我的团队" name="tuandui">
				<div>
					<span>等级：</span>
					<el-select v-model="types" style="width:150px;margin-left: 10px;" @change="animeDat(types)">
						<el-option v-for="item in typesList" :key="item.type" :label="item.name" :value="item.type">
						</el-option>
					</el-select>&nbsp;&nbsp;&nbsp;
				</div>
				<el-table v-loading="tableDataLoading" :data="tuanduiData.records">
					<el-table-column fixed prop="userId" label="id" width="80">
					</el-table-column>
					<el-table-column prop="userName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<div style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
								{{scope.row.userName ? scope.row.userName : '未绑定'}}
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像">
						<template slot-scope="scope">
							<div style="margin-top: 5px;" v-if="scope.row.avatar">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
								</el-popover>
							</div>
							<div v-else><img style="width: 50px; height: 50px" src="~@/assets/img/avatar.png" alt=""
									slot="reference"></div>
						</template>
					</el-table-column>
					<el-table-column prop="money" label="收益(单位:元)">
					</el-table-column>
					<!-- <el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeTd" @current-change="handleCurrentChangeTd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tuanduiData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的优惠券" name="message">
				<el-table v-loading="tableDataLoading" :data="userDataLl.records">
					<el-table-column fixed prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="couponName" label="优惠券名称">
					</el-table-column>
					<el-table-column prop="couponPicture" label="优惠券图片">
						<template slot-scope="scope">
							<img :src="scope.row.couponPicture" style="width: 50px; height: 50px;" />
						</template>
					</el-table-column>
					<el-table-column prop="money" label="优惠券金额">
					</el-table-column>
					<el-table-column prop="minMoney" label="最低消费">
					</el-table-column>
					<el-table-column prop="status" label="使用类型">
						<template slot-scope="scope">
							<span v-if="scope.row.status==0">正常</span>
							<span v-else-if="scope.row.status==1">已使用</span>
							<span v-else-if="scope.row.status==2">已失效</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeYhq" @current-change="handleCurrentChangeYhq"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataLl.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的足迹" name="messageDp">
				<el-table v-loading="tableDataLoading" :data="userDataLl.list">
					<el-table-column prop="id" label="编号" fixed="left" width="80"></el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="goodName" label="商品名称" width="200"></el-table-column>
					<el-table-column prop="goodTitle" label="商品描述" width="200"></el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="150">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;">
								<div style="margin: 2px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="price" label="价格">
					</el-table-column>
					<el-table-column prop="isFreeMail" label="是否包邮">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.isFreeMail==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="freeMoney" label="邮费">
						<template slot-scope="scope">
							<span style="color: green;">{{scope.row.freeMoney?scope.row.freeMoney:0}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="visitTime" label="创建时间" width="160">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeLl" @current-change="handleCurrentChangeLl"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataLl.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的粉丝" name="fans">
				<el-table v-loading="tableDataLoading" :data="fensiData.list">
					<el-table-column prop="userId" label="编号" width="80"></el-table-column>
					<el-table-column prop="userName" label="用户名">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.userId)">{{ scope.row.userName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像">
						<template slot-scope="scope">
							<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
								height="40">
							<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
						</template>
					</el-table-column>
					<el-table-column prop="isMutualFollow" label="是否关注" align="center">
						<template slot-scope="scope">
							<div v-if='scope.row.isMutualFollow==1' style="color: #0074D9;cursor:pointer">已关注</div>
							<div v-else style="color: #0074D9;">未关注</div>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="status" label="是否关注" align="center">
						<template slot-scope="scope">
							<div v-if='scope.row.status==2' style="color: #0074D9;">未关注</div>
							<div v-if='scope.row.status==1' style="color: #0074D9;cursor:pointer">已关注</div>
						</template>
					</el-table-column>
					<el-table-column prop="followCount" label="粉丝数" width="160">
					</el-table-column>
					<el-table-column prop="goodCount" label="点赞数" width="160">
					</el-table-column> -->
					<el-table-column prop="createTimeStr" label="创建时间">
					</el-table-column>
					<!-- <el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" v-if='scope.row.status==1'
								@click="select(scope.row)">取消关注</el-button>
							<el-button size="mini" type="danger" v-if='scope.row.status==2'
								@click="select(scope.row)">关注TA</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeFs" @current-change="handleCurrentChangeFs"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="fensiData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的关注" name="guanzhu">
				<el-table v-loading="tableDataLoading" :data="guanzhuData.list">
					<el-table-column prop="userId" label="编号" width="80"></el-table-column>
					<el-table-column prop="userName" label="用户名">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.userId)">{{ scope.row.userName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像">
						<template slot-scope="scope">
							<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
								height="40">
							<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
						</template>
					</el-table-column>
					
					<!-- 
					<el-table-column prop="followCount" label="粉丝数" width="160">
					</el-table-column>
					<el-table-column prop="goodCount" label="点赞数" width="160">
					</el-table-column> -->
					<el-table-column prop="createTimeStr" label="创建时间">
					</el-table-column>
					<!-- <el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" v-if='scope.row.status==1'
								@click="select(scope.row)">取消关注</el-button>
							<el-button size="mini" type="danger" v-if='scope.row.status==2'
								@click="select(scope.row)">关注TA</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeGz" @current-change="handleCurrentChangeGz"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="guanzhuData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的黑名单" name="heimingdan">
				<el-table v-loading="tableDataLoading" :data="guanzhuData.records">
					<el-table-column prop="id" label="编号" width="80"></el-table-column>
					<el-table-column prop="blockUserName" label="用户名">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.userId)">{{ scope.row.blockUserName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="blockAvatar" label="用户头像">
						<template slot-scope="scope">
							<img v-if="scope.row.blockAvatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
								height="40">
							<img v-else :src="scope.row.blockAvatar" alt="" width="40" height="40">
						</template>
					</el-table-column>
					<el-table-column prop="blockPhone" label="电话">
					</el-table-column>
					<el-table-column prop="blockTime" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeHmd" @current-change="handleCurrentChangeHmd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="guanzhuData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的收藏" name="shoucang">
				<el-table v-loading="tableDataLoading" :data="userDataCp.records">
					<el-table-column prop="goodId" label="编号" fixed="left" width="80">
					</el-table-column>
					<!-- <el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column> -->
					<el-table-column prop="goodName" label="商品名称" width="200"></el-table-column>
					<el-table-column prop="goodTitle" label="商品描述" width="200"></el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="150">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;">
								<div style="margin: 2px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="goodPrice" label="价格">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<!-- <el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="selectShop(scope.row,2)">取消收藏</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeCp" @current-change="handleCurrentChangeCp"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataCp.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的想要" name="xiangyao">
				<el-table v-loading="tableDataLoading" :data="userDataCp.records">
					<el-table-column prop="goodId" label="编号" fixed="left" width="80">
					</el-table-column>
					<!-- <el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column> -->
					<el-table-column prop="goodName" label="商品名称" width="200"></el-table-column>
					<el-table-column prop="goodTitle" label="商品描述" width="200"></el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="150">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;">
								<div style="margin: 2px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="goodPrice" label="价格">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<!-- <el-table-column fixed="right" prop="status" label="操作" width="100">
						<template slot-scope="scope">
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="selectShop(scope.row,2)">取消收藏</el-button>
						</template>
					</el-table-column> -->
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeCp" @current-change="handleCurrentChangeCp"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="userDataCp.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的动态" name="dongtai">
				<el-table v-loading="tableDataLoading" :data="dongtaiData.records">
					<el-table-column fixed prop="trendsId" label="编号" width="80"></el-table-column>
					<el-table-column label="动态内容" prop="trendsContent" width="300">
						<template slot-scope="scope">
						  <el-popover placement="top-start" title="" trigger="hover">
						  	<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;" slot="reference">{{scope.row.trendsContent}}</div>
						  	<div style="width: 300px;">{{scope.row.trendsContent}}</div>
						  </el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="trendsImage" label="动态图片" width="200">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;" v-if="scope.row.trendsImage">
								<div style="margin: 2px;" v-for="(item,index) in scope.row.trendsImage.split(',')"
									:key="index">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="浏览量" prop="browseCount" width="80">
					</el-table-column>
					<el-table-column label="视频地址" prop="videoUrl" width="160">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" v-if="scope.row.videoUrl"
								style="margin: 5px;" @click="playVideo(scope.row.videoUrl)">播放视频
							</el-button>
						</template>
					</el-table-column>
					<el-table-column label="省市区" prop="province" width="160">
						<template slot-scope="scope">
							<div>
								{{scope.row.province}}{{scope.row.city}}{{scope.row.district}}
							</div>
						</template>
					</el-table-column>
					<el-table-column label="经纬度" prop="lng" width="200">
						<template slot-scope="scope">
							<div> 经度：{{scope.row.lng}}</div>
							<div> 纬度：{{scope.row.lat}}</div>
						</template>
					</el-table-column>
					<el-table-column label="审核理由" prop="auditContent" width="200">
						<template slot-scope="scope">
						  <el-popover placement="top-start" title="" trigger="hover">
						  	<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;" slot="reference">{{scope.row.auditContent}}</div>
						  	<div style="width: 300px;">{{scope.row.auditContent}}</div>
						  </el-popover>
						</template>
					</el-table-column>
					<el-table-column label="创建时间" prop="createTime" width="150">
					</el-table-column>
					<el-table-column label="状态" prop="status" fixed="right">
						<template slot-scope="scope">
							<span style="color: #ff4949;" v-if="scope.row.status === 0 ">待审核</span>
							<span style="color: #13ce66;" v-if="scope.row.status === 1 ">已通过</span>
							<span style="color: #ff4949;" v-if="scope.row.status === 2 ">已拒绝</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeDt" @current-change="handleCurrentChangeDt"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="dongtaiData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的卖出" name="maichu">
				<el-table v-loading="tableDataLoading" :data="dingdanData.records">
					<el-table-column prop="orderId" label="编号" width="50"></el-table-column>
					<el-table-column prop="userName" label="下单用户">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.userId)">{{ scope.row.userName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
					<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
					<el-table-column prop="couponMoney" label="优惠券金额"></el-table-column>
					<el-table-column prop="orderMoney" label="订单金额"></el-table-column>
					<el-table-column prop="totalPrice" label="支付金额"></el-table-column>
					<el-table-column prop="isPay" label="是否是支付">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.isPay==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="retrieveType" label="是否回收订单">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.retrieveType==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="recoveryName" label="商品信息" width="300">
						<template slot-scope="scope">
							<div>
								<img v-if="scope.row.goods" :src="scope.row.goods.coverImg" style="width: 60px;height: 60px;float: left;"/>
								<div style="display: inline-block;width: 70%;margin-left: 10px;">
									<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.goodTitle}}</div>
									<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="支付类型">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.payWay == 1">app微信</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 2">微信公众号</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 3">微信小程序</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 4">app支付宝</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 5">支付宝H5</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 6">余额</span>
							<span v-else>-</span>
						</template>
					</el-table-column>
					
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="payTime" label="支付时间" width="170">
					</el-table-column>
					<el-table-column prop="sendTime" label="发货时间" width="170">
					</el-table-column>
					<el-table-column prop="dealTime" label="成交时间" width="170">
					</el-table-column>
					<el-table-column prop="cancelTime" label="取消时间" width="170">
					</el-table-column>
					<el-table-column prop="isEvaluate" label="是否已评论" width="80">
						<template slot-scope="scope">
							<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
							<span style="color: #999;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column label="状态">
						<template slot-scope="scope">
							<span  v-if="scope.row.status == 0">待支付</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeDd" @current-change="handleCurrentChangeDd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="dingdanData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的买入" name="dingdan">
				<el-table v-loading="tableDataLoading" :data="mairuData.records">
					<el-table-column prop="orderId" label="编号" width="50"></el-table-column>
					<el-table-column prop="sellerName" label="卖家用户">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.sellerId)">{{ scope.row.sellerName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sellerPhone" label="卖家用户手机号"></el-table-column>
					<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
					<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
					<el-table-column prop="couponMoney" label="优惠券金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.couponMoney?scope.row.couponMoney:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="orderMoney" label="订单金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.orderMoney?scope.row.orderMoney:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="totalPrice" label="支付金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.totalPrice?scope.row.totalPrice:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="userName" label="一级佣金">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.firstUserId)">{{ scope.row.firstCommission?scope.row.firstCommission:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="userName" label="二级级佣金">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates(scope.row.secondUserId)">{{ scope.row.secondCommission?scope.row.secondCommission:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="trackingNumber" label="快递单号" width="160">
					</el-table-column>
					<el-table-column prop="recoveryName" label="商品信息" width="300">
						<template slot-scope="scope">
							<div>
								<img v-if="scope.row.goods" :src="scope.row.goods.coverImg" style="width: 60px;height: 60px;float: left;"/>
								<div style="display: inline-block;width: 70%;margin-left: 10px;">
									<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.goodTitle}}</div>
									<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="remarks" label="备注" width="200"></el-table-column>
					<el-table-column prop="buyerName" label=" 收货人姓名" width="140">
					</el-table-column>
					<el-table-column prop="buyerPhone" label="收货人电话" width="160">
					</el-table-column>
					<el-table-column prop="addressDetail" label="收货地址" width="200">
					</el-table-column>
					<el-table-column label="支付类型">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.payWay == 1">app微信</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 2">微信公众号</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 3">微信小程序</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 4">app支付宝</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 5">支付宝H5</span>
							<span style="color: #4f9dec;cursor: pointer;" v-else-if="scope.row.payWay == 6">余额</span>
							<span v-else>-</span>
						</template>
					</el-table-column>
					<el-table-column label="状态" fixed="right">
						<template slot-scope="scope">
							<span  v-if="scope.row.status == 0">待支付</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="payTime" label="支付时间" width="170">
					</el-table-column>
					<el-table-column prop="sendTime" label="发货时间" width="170">
					</el-table-column>
					<el-table-column prop="dealTime" label="成交时间" width="170">
					</el-table-column>
					<el-table-column prop="cancelTime" label="取消时间" width="170">
					</el-table-column>
					<el-table-column prop="isEvaluate" label="是否已评论" width="80">
						<template slot-scope="scope">
							<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
							<span style="color: #999;" v-else>否</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeMr" @current-change="handleCurrentChangeMr"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="mairuData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的发布" name="fabu">
				<el-table v-loading="tableDataLoading" :data="takeData.records">
					<el-table-column prop="goodId" label="编号" fixed width="80"></el-table-column>
					<el-table-column fixed="left" prop="isRecommend" label="是否推荐">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.isRecommend==1">是</span>
							<span style="color: red;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column label="用户昵称" prop="realName">
						<template slot-scope="scope">
							<span style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">{{
									scope.row.userName ? scope.row.userName : '未绑定'
								}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="goodStatus" label="是否是回收商品">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.goodStatus==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="degreeName" label="新旧程度">
					</el-table-column>
					<el-table-column prop="goodName" label="商品名称" width="200"></el-table-column>
					<el-table-column prop="goodTitle" label="商品描述" width="200"></el-table-column>
					<el-table-column prop="coverImg" label="封面图" width="150">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;">
								<div style="margin: 2px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.coverImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.coverImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="descImg" label="描述图" width="200">
						<template slot-scope="scope">
							<div style="display:flex;flex-wrap: wrap;" v-if=" scope.row.descImg">
								<div style="margin: 2px;" v-for="(item,index) in scope.row.descImg.split(',')"
									:key="index">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="item" alt="" slot="reference">
										<img style="width: 300px; height: 300px" :src="item" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="province" label="省" width="100"></el-table-column>
					<el-table-column prop="city" label="市" width="100"></el-table-column>
					<el-table-column prop="district" label="区" width="100"></el-table-column>
					<el-table-column prop="address" label="详细地址" width="200"></el-table-column>
					<el-table-column prop="lng" label="经度" width="200"></el-table-column>
					<el-table-column prop="lat" label="纬度" width="200"></el-table-column>
					<el-table-column prop="goodPrice" label="标价" width="200">
					</el-table-column>
					<el-table-column prop="stock" label="库存" width="200">
					</el-table-column>
					<el-table-column prop="isFreeMail" label="是否包邮" width="200">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.isFreeMail==1">是</span>
							<span style="color: green;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="freeMoney" label="邮费">
						<template slot-scope="scope">
							<span style="color: green;">{{scope.row.freeMoney?scope.row.freeMoney:0}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="outStock" label="销量">
					</el-table-column>
					<el-table-column prop="browseCount" label="浏览量">
					</el-table-column>
					<el-table-column prop="needCount" label="想要人数量">
					</el-table-column>
					<el-table-column prop="remark" label="审核理由" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.remark?scope.row.remark:'暂无'}}</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					
					<el-table-column fixed="right" prop="status" label="是否上架">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.isEnable==1">是</span>
							<span style="color: red;" v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column fixed="right" prop="status" label="状态">
						<template slot-scope="scope">
							<span style="color: green;" v-if="scope.row.status==0">待审核</span>
							<span style="color: green;" v-if="scope.row.status==1">上架</span>
							<span style="color: red;" v-if="scope.row.status==2">审核未通过</span>
							<span style="color: red;" v-if="scope.row.status==3">已售空</span>
							<span style="color: red;" v-if="scope.row.status==4">已封禁</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeFb" @current-change="handleCurrentChangeFb"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="takeData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我发布的回收订单" name="maichuHs">
				<el-table v-loading="tableDataLoading" :data="dingdanData.records">
					<el-table-column prop="orderId" label="编号" width="50" fixed="left"></el-table-column>
					<el-table-column prop="buyerName" label="上门员工"  fixed="left">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates1(scope.row.buyerId)">{{ scope.row.buyerName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
					<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
					
					<el-table-column prop="orderMoney" label="预估金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.orderMoney?scope.row.orderMoney:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="totalPrice" label="实付金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.totalPrice?scope.row.totalPrice:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="recoveryName" label="商品信息" width="300">
						<template slot-scope="scope">
							<div>
								<img :src="scope.row.brandImg" style="width: 60px;height: 60px;float: left;"/>
								<div style="display: inline-block;width: 70%;margin-left: 10px;">
									<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.recoveryName}}</div>
									<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="状态" fixed="right">
						<template slot-scope="scope">
							<!-- <span v-if="scope.row.status == 0">待支付</span>
							<span style="cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span> -->
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 6">待回收</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 7">已回收</span>
							<span style="color: #999;cursor: pointer;" v-if="scope.row.status == 8">待取货</span>
						</template>
					</el-table-column>
					<el-table-column prop="deliveryTime" label="取货时间" width="170">
					</el-table-column>
					<el-table-column prop="cancelTime" label="取消时间" width="170">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="isEvaluate" label="是否已评论" width="80">
						<template slot-scope="scope">
							<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
							<span style="color: #999;" v-else>否</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeHs" @current-change="handleCurrentChangeHs"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="dingdanData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我上门的回收订单" name="maichuHsYg">
				<el-table v-loading="tableDataLoading" :data="dingdanData.records">
					<el-table-column prop="orderId" label="编号" width="50" fixed="left"></el-table-column>
					<el-table-column prop="sellerName" label="下单用户"  fixed="left">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer"
								@click="updates1(scope.row.sellerId)">{{ scope.row.sellerName }}</span>
						</template>
					</el-table-column>
					
					<el-table-column prop="phone" label="下单用户手机号"></el-table-column>
					<el-table-column prop="orderNumber" label="订单编号" width="200"></el-table-column>
					
					<el-table-column prop="orderMoney" label="预估金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.orderMoney?scope.row.orderMoney:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="totalPrice" label="实付金额">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.totalPrice?scope.row.totalPrice:0 }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="label" label="商品类型"></el-table-column>
					<el-table-column prop="typeName" label="商品分类"></el-table-column>
					<el-table-column prop="brandName" label="品牌名称">
					</el-table-column>
					<el-table-column prop="recoveryName" label="商品信息" width="300">
						<template slot-scope="scope">
							<div>
								<img :src="scope.row.brandImg" style="width: 60px;height: 60px;float: left;"/>
								<div style="display: inline-block;width: 70%;margin-left: 10px;">
									<div style="font-size: 16px;color: #666;font-weight: 600;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 1;overflow: hidden;max-height:30px;">{{scope.row.recoveryName}}</div>
									<div style="font-size: 12px;color: #999;line-height: 20px;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;overflow: hidden;max-height:50px;">{{scope.row.formName}}</div>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column label="状态" fixed="right">
						<template slot-scope="scope">
							<!-- <span v-if="scope.row.status == 0">待支付</span>
							<span style="cursor: pointer;" v-if="scope.row.status == 1">待发货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 2">待收货</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 3">待评价</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 4">已完成</span> -->
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 5">已取消</span>
							<span style="color: #4f9dec;cursor: pointer;" v-if="scope.row.status == 6">待回收</span>
							<span style="color: red;cursor: pointer;" v-if="scope.row.status == 7">已回收</span>
							<span style="color: #999;cursor: pointer;" v-if="scope.row.status == 8">待取货</span>
						</template>
					</el-table-column>
					<el-table-column prop="deliveryTime" label="取货时间" width="170">
					</el-table-column>
					<el-table-column prop="cancelTime" label="取消时间" width="170">
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="170">
					</el-table-column>
					<el-table-column prop="isEvaluate" label="是否已评论" width="80">
						<template slot-scope="scope">
							<span style="color: red;" v-if="scope.row.isEvaluate == 1">是</span>
							<span style="color: #999;" v-else>否</span>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeHs" @current-change="handleCurrentChangeHs"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="dingdanData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="聊天记录" name="ltjl">
				<el-table v-loading="tableDataLoading" :data="liaotianData.records">
					<el-table-column fixed prop="chatConversationId" label="id" width="80">
					</el-table-column>
					<el-table-column prop="nickName" label="用户昵称" width="150">
						<template slot-scope="scope">
							<div style="color: #4f9dec;cursor: pointer;">
								{{scope.row.userName ? scope.row.userName : '未绑定'}}
							</div>
							<div style="color: #4f9dec;cursor: pointer;" @click="updates1(scope.row.byUserId)">
								{{scope.row.byUserName ? scope.row.byUserName : '未绑定'}}
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="picture" label="用户头像">
						<template slot-scope="scope">
							<div v-if="scope.row.avatar == null || scope.row.avatar == ''">
								暂无图片
							</div>
							<div v-else>
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.avatar" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.avatar" alt="">
								</el-popover>
							</div>
							<div v-if="scope.row.byAvatar == null || scope.row.byAvatar == ''">
								暂无图片
							</div>
							<div v-else style="margin-top: 5px;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.byAvatar" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.byAvatar" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="最新聊天内容">
						<template slot-scope="scope">
							<div v-if="scope.row.messageType==1">{{scope.row.content}}</div>
							<div v-if="scope.row.messageType==2">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
								</el-popover>
							</div>
				 		<div v-if="scope.row.messageType==3">
								<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
							</div>
							<div v-if="scope.row.messageType==4">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px"
										:src="'https://xxpwadmin.xianmxkj.com/emoji/'+scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px"
										:src="'https://xxpwadmin.xianmxkj.com/emoji/'+scope.row.content" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="updateTime" label="创建时间" width="160">
					</el-table-column>
					<el-table-column fixed='right' prop="contentCount" label="状态" width="100">
						<template slot-scope="scope">
							<span style="color: #4f9dec;" v-if="scope.row.contentCount==0 ">未读</span>
							<span v-if="scope.row.contentCount == 1 ">已读</span>
						</template>
					</el-table-column>
					<el-table-column fixed='right' label="操作" width="150">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" @click="complainDetails(scope.row)">聊天内容
							</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeLtjl" @current-change="handleCurrentChangeLtjl"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="liaotianData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<el-tab-pane label="我的消息" name="xiaoxi">
				<el-table v-loading="tableDataLoading" :data="tousuData.list">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="title" label="消息标题">
					</el-table-column>
					<el-table-column prop="content" label="消息内容">
					</el-table-column>
					<el-table-column prop="createAt" label="创建时间">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeWdxx" @current-change="handleCurrentChangeWdxx"
						:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next" :total="tousuData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="我的黑名单" name="heimingdan">
				<el-table v-loading="tableDataLoading" :data="heimingdanData.records">
					<el-table-column prop="blacklistId" label="编号" width="80"></el-table-column>
					<el-table-column prop="userName" label="用户名">
						<template slot-scope="scope">
							<span style="color: #f56c6c;cursor:pointer" v-if="scope.row.user"
								@click="updates1(scope.row.byUserId)">{{ scope.row.user.userName }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="avatar" label="用户头像">
						<template slot-scope="scope">
							<img v-if="scope.row.user==null" src="~@/assets/img/avatar.png" alt="" width="40"
								height="40">
							<img v-else :src="scope.row.user.avatar" alt="" width="40" height="40">
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<el-table-column fixed="right" prop="status" label="操作" width="130">
						<template slot-scope="scope">
							<el-button size="mini" type="warning" :disabled="!isAuth('userList:delete')"
								@click="selectHmd(scope.row.byUserId)">拉出黑名单</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeHmd" @current-change="handleCurrentChangeHmd"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="heimingdanData.total">
					</el-pagination>
				</div>
			</el-tab-pane> -->
			<!-- 操作日志 -->
			<el-tab-pane label="操作日志" name="caozuo">
				<el-table v-loading="tableDataLoading" :data="tableData.list">
					<el-table-column prop="id" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="operation" label="用户操作" width="100">
					</el-table-column>
					<el-table-column prop="request_uri" label="请求URL" width="200">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.request_uri}}</div>
								<div style="width: 300px;word-break: break-all;">{{scope.row.request_uri}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="request_method" label="请求方式" width="130">
					</el-table-column>
					<el-table-column prop="requestParams" label="请求参数" width="200">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.requestParams}}</div>
								<div style="width: 300px;word-break: break-all;">{{scope.row.requestParams}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="requestTime" label="请求时长" width="80">
						<template slot-scope="scope">
							<div>{{scope.row.requestTime}}ms</div>
						</template>
					</el-table-column>
					<el-table-column prop="ip" label="操作IP " width="160">
					</el-table-column>
					<el-table-column prop="userAgent" label="用户代理">
						<template slot-scope="scope">
							<el-popover placement="top-start" title="" trigger="hover">
								<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
									slot="reference">{{scope.row.userAgent}}</div>
								<div style="width: 300px;word-break: break-all;">{{scope.row.userAgent}}</div>
							</el-popover>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="操作时间" width="160">
					</el-table-column>
					<el-table-column prop="status" label="状态" width="100">
						<template slot-scope="scope">
							<div style="color: #13ce66;" v-if="scope.row.status==1">操作成功</div>
							<div style="color: #ff4949;" v-else>失败</div>
						</template>
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeCzrz" @current-change="handleCurrentChangeCzrz"
						:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
					</el-pagination>
				</div>
			</el-tab-pane>
			<!-- 不可提现添加数值 -->
			<el-dialog :title="'修改'+titles" :visible.sync="dialogFormVisible1" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">修改类型：</span>
					<el-radio-group v-model="type">
						<el-radio :label="1">添加</el-radio>
						<el-radio :label="2">减少</el-radio>
					</el-radio-group>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">{{titles}}：</span>
					<el-input style="width:50%;" v-model="money" type="number" :min="0" :max="100" :controls="false"
						:placeholder="'请输入'+titles"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible1 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo1()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改年龄 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisible2" center>
				<div style="margin-bottom: 10px;"  v-if="indexType!=4&&indexType!=5">
					<span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
					<el-input style="width:50%;" v-model="age" type="number" :min="0" :controls="false"
						placeholder="请输入年龄"></el-input>
				</div>
				<div style="margin-bottom: 10px;" v-if="indexType==4||indexType==5">
					<span style="width: 200px;display: inline-block;text-align: right;">佣金比例：</span>
					<el-input style="width:50%;" v-model="age" type="number" :min="0" :controls="false"
						placeholder="输入佣金比例"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible2 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo2()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改年龄 -->
			<el-dialog title="修改自动回复" :visible.sync="dialogFormVisible5" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">自动回复：</span>
					<el-input style="width:50%;" v-model="msg" type="text" placeholder="请输入自动回复"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible5 = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeTo3()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 聊天内容 -->
			<el-dialog title="聊天内容" :visible.sync="dialogFormVisible4" center>
				<el-table v-loading="tableDataLoading1" :data="pinglunDatas.records">
					<el-table-column prop="commentId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="nickName" label="用户昵称">
						<template slot-scope="scope">
							<div style="color: #4f9dec;cursor: pointer;" @click="updates(scope.row.userId)">
								{{scope.row.nickName ? scope.row.nickName : '未绑定'}}
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="imageUrl" label="用户头像">
						<template slot-scope="scope">
							<div v-if="scope.row.imageUrl == null || scope.row.imageUrl == ''">
								暂无图片
							</div>
							<div v-else>
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.imageUrl" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.imageUrl" alt="">
								</el-popover>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="content" label="信息内容" width="280">
						<template slot-scope="scope">
							<div>{{scope.row.content}}</div>
							<!-- <div v-if="scope.row.messageType==2">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px" :src="scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px" :src="scope.row.content" alt="">
								</el-popover>
							</div>
							<div v-if="scope.row.messageType==3">
								<audio :src="scope.row.content" type="audio/wav" controls="controls"></audio>
							</div>
							<div v-if="scope.row.messageType==4">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px"
										:src="'https://xianyuadmin.xianmaxiong.com/emoji/'+scope.row.content" alt=""
										slot="reference">
									<img style="width: 200px; height: 200px"
										:src="'https://xianyuadmin.xianmaxiong.com/emoji/'+scope.row.content" alt="">
								</el-popover>
							</div> -->
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="150">
					</el-table-column>
				</el-table>
				<div style="text-align: center;margin-top: 10px;">
					<el-pagination @size-change="handleSizeChangeLtnr" @current-change="handleCurrentChangeLtnr"
						:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit1" :current-page="page1"
						layout="total,sizes, prev, pager, next" :total="pinglunDatas.total">
					</el-pagination>
				</div>
			</el-dialog>
			<!-- 添加/修改常用语 -->
			<el-dialog :title="title2" :visible.sync="dialogFormVisible3" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">常用语：</span>
					<el-input style="width:50%;" v-model="contents" type="text" placeholder="请输入常用语"></el-input>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisible3 = false">取 消</el-button>
					<el-button type="primary" @click="addGuanjianci()">确 定</el-button>
				</div>
			</el-dialog>
			<!-- 修改信息 -->
			<el-dialog title="修改信息" :visible.sync="dialogFormVisibleU" center>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">微信名称：</span>
					<el-input style="width:50%;" v-model="userNameU" type="text"  placeholder="请输入微信名称"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">手机号：</span>
					<el-input style="width:50%;" v-model="phoneU" type="text"  placeholder="请输入手机号"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请人邀请码：</span>
					<el-input style="width:50%;" v-model="inviterCodeU" type="text"  placeholder="请输入邀请人邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">邀请码：</span>
					<el-input style="width:50%;" v-model="invitationCodeU" type="text"  placeholder="请输入邀请码"></el-input>
				</div>
				<div style="margin-bottom: 10px;">
					<span style="width: 200px;display: inline-block;text-align: right;">图像：</span>
					<div style="display: inline-block;">
						<el-upload class="avatar-uploader" v-model="avatarU"
							:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
							:on-success="handleAvatarSuccess1">
							<img v-if="avatarU" :src="avatarU" class="avatar"
								style="width: 148px;height: 148px;" />
							<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
						</el-upload>
					</div>
				</div>
				<div slot="footer" class="dialog-footer">
					<el-button @click="dialogFormVisibleU = false">取 消</el-button>
					<el-button type="primary" @click="StairNoticeToU()">确 定</el-button>
				</div>
			</el-dialog>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				openValue: 1,
				closeValue: 0,
				state: 0,
				limit: 10,
				page: 1,
				limit1: 10,
				page1: 1,
				size: 10,
				userId: '',
				money: '',
				title: '',
				content: '',
				phone: '',
				startTime: '',
				endTime: '',
				invitationCode: '',
				feiDatamin: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				tablejifen: '',
				autonymData: {},
				tablemoney: {},
				tablenum: {},
				tableData: {},
				tableDataSm:{},
				userData: {},
				userDataLl: {},
				userDataCp: {},
				userDataJp: {},
				fangkeData: {},
				tableDatamin: [],
				withdrawData: {},
				walletData: {},
				rechargeData: {},
				sendData: [],
				takeData: {},
				jiedanData: {},
				dingdanData: {},
				mairuData:{},
				fensiData: {},
				guanzhuData: {},
				tableDataZz: {},
				activeName: 'first',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				dialogFormVisible4: false,
				dialogFormVisible5: false,
				tableDataLoading: true,
				tableDataLoading1: true,
				relation_id: '',
				relationId: '',
				tkstatus: '',
				invitation: '',
				nowMonthOver: '',
				lastMonthOver: '',
				nowMonthPaid: '',
				lastMonthPaid: '',
				nowMonthOrderNumber: '',
				nowDayOrderNumber: '',
				hasCash: '',
				search: 0,
				classifyIds: 0,
				statusId: -1,
				myPhone: '',
				type: '',
				age: '',
				msg: '',
				chatConversationId: '',
				contents: '',
				guanjianciId: '',
				title2: '添加关键词',
				liaotianData: {},
				huihuaData: {},
				guanjianciData: {},
				tuanduiData: {},
				userId: '',
				tousuData: {},
				dongtaiData: {},
				dianzanData: {},
				pinglunData: {},
				pinglunDatas: {},
				dashangData: {},
				types: 1,
				typesList: [{
						type: 1,
						name: '一级'
					},
					{
						type: 2,
						name: '二级'
					}
				],
				states: 3,
				statesnum: [{
					value: 0,
					label: '投保'
				}, {
					value: 1,
					label: '竞拍中'
				}, {
					value: 2,
					label: '已结束'
				}],
				typeLl: 1,
				// 修改信息
				dialogFormVisibleU:false,
				inviterCodeU:'',
				avatarU:'',
				userNameU:'',
				phoneU:'',
				invitationCodeU:'',
				indexType:'',
				classify:1,
				heimingdanData: {},
				titles:'',
				
			}
		},
		// watch:{
		// 	userId(name){
		// 		this.userId = this.$route.query.userId
		// 		console.log('this.userId',this.userId)
		// 	}
		// },
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail1',
					query: {
						userId: userId
					}
				})
			},
			// 详情跳转
			updates1(userId) {
				this.$router.push({
					path: '/userDetail1',
					query: {
						userId: userId
					}
				})
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			// tabs切换
			handleClick(tab, event) {
				if (tab._props.label == '用户详情') {
					this.dataSelect()
				}
				if (tab._props.label == '实名信息') {
					this.autonymSelect()
				}
				

				if (tab._props.label == '提现记录') {
					this.limit = 10,
						this.page = 1,
						this.withdrawSelect()
				}
				if (tab._props.label == '钱包明细') {
					this.limit = 10
					this.page = 1
					this.walletSelect()
				}
				if (tab._props.label == '支付明细') {
					this.limit = 10
					this.page = 1
					this.rechargeSelect()
				}
				if (tab._props.label == '信用分明细') {
					this.limit = 10
					this.page = 1
					this.walletSelectXyf()
				}
				if (tab._props.label == '金币明细') {
					this.limit = 10
					this.page = 1
					this.walletSelectJb()
				}
				
				if (tab._props.label == '我的接单') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.jiedanSelect()
				}
				if (tab._props.label == '我的发布') {
					this.limit = 10
					this.page = 1
					this.takeSelect()
				}
				if (tab._props.label == '我的收藏') {
					this.limit = 10
					this.page = 1
					this.classify = 1
					this.InformationSelect()
				}
				
				if (tab._props.label == '我的想要') {
					this.limit = 10
					this.page = 1
					this.classify = 2
					this.InformationSelect()
				}
				if (tab._props.label == '我的买入') {
					this.limit = 10
					this.page = 1
					this.types = 2
					this.mairuSelect()
				}
				if (tab._props.label == '我的卖出') {
					this.limit = 10
					this.page = 1
					this.types = 1
					this.dingdanSelect()
				}
				if (tab._props.label == '我发布的回收订单') {
					this.limit = 10
					this.page = 1
					this.types = 1
					this.huishouSelect()
				}
				if (tab._props.label == '我上门的回收订单') {
					this.limit = 10
					this.page = 1
					this.types = 2
					this.huishouSelect()
				}
				
				if (tab._props.label == '我的优惠券') {
					this.limit = 10
					this.page = 1
					this.youhuiquanSelect()
				}
				if (tab._props.label == '我的足迹') {
					this.limit = 10
					this.page = 1
					this.typeLl = 2
					this.userSelect()
				}
				if (tab._props.label == '我的粉丝') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.fensiSelect()
				}
				if (tab._props.label == '我的关注') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.guanzhuSelect()
				}
				
				
				if (tab._props.label == '我的访客') {
					this.limit = 10
					this.page = 1
					this.state = 8
					this.flag = 1
					this.fangkeSelect()
				}
				if (tab._props.label == '聊天记录') {
					this.limit = 10
					this.page = 1
					this.liaotianSelect()
				}
				if (tab._props.label == '积分明细') {
					this.limit = 10
					this.page = 1
					this.search = 0
					this.jingpaiSelect()
				}
				
				if (tab._props.label == '我的投诉') {
					this.limit = 10
					this.page = 1
					this.states = 3
					this.tousuSelect()
				}
				if (tab._props.label == '我的消息') {
					this.limit = 10
					this.page = 1
					this.states = 5
					this.tousuSelect()
				}
				
				if (tab._props.label == '我的动态') {
					this.limit = 10
					this.page = 1
					this.dongtaiSelect()
				}
				if (tab._props.label == '我的喜欢') {
					this.limit = 10
					this.page = 1
					this.dianzanSelect()
				}

				if (tab._props.label == '我的打赏') {
					this.limit = 10
					this.page = 1
					this.dashangSelect()
				}
				
				if (tab._props.label == '消息推送') {
					this.userclass = 8
				}
				if (tab._props.label == '我的团队') {
					this.limit = 10
					this.page = 1
					this.types = 1
					this.tuanduiSelect1()
				}
				if (tab._props.label == '我的黑名单') {
					this.limit = 10
					this.page = 1
					this.state = 0
					this.heimingdanSelect()
				}
				if (tab._props.label == '操作日志') {
					this.limit = 10
					this.page = 1
					this.dataSelectCzrz()
				}
			},
			handleSizeChangeCzrz(val) {
				this.limit = val
				this.dataSelectCzrz()
			},
			handleCurrentChangeCzrz(val) {
				this.page = val
				this.dataSelectCzrz()
			},
			handleSizeChange(val) {
				this.limit = val
				this.teamSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.teamSelect()
			},
			handleSizeChangeTx(val) {
				this.limit = val
				this.withdrawSelect()
			},
			handleCurrentChangeTx(val) {
				this.page = val
				this.withdrawSelect()
			},
			handleSizeChangeQbmx(val) {
				this.limit = val
				this.walletSelect()
			},
			handleCurrentChangeQbmx(val) {
				this.page = val
				this.walletSelect()
			},
			handleSizeChangeXyf(val) {
				this.limit = val
				this.walletSelectXyf()
			},
			handleCurrentChangeXyf(val) {
				this.page = val
				this.walletSelectXyf()
			},
			handleSizeChangeJb(val) {
				this.limit = val
				this.walletSelectJb()
			},
			handleCurrentChangeJb(val) {
				this.page = val
				this.walletSelectJb()
			},
			handleSizeChangeCzmx(val) {
				this.limit = val
				this.rechargeSelect()
			},
			handleCurrentChangeCzmx(val) {
				this.page = val
				this.rechargeSelect()
			},
			handleSizeChangeDd(val) {
				this.limit = val
				this.dingdanSelect()
			},
			handleCurrentChangeDd(val) {
				this.page = val
				this.dingdanSelect()
			},
			handleSizeChangeMr(val) {
				this.limit = val
				this.mairuSelect()
			},
			handleCurrentChangeMr(val) {
				this.page = val
				this.mairuSelect()
			},
			handleSizeChangeHs(val) {
				this.limit = val
				this.huishouSelect()
			},
			handleCurrentChangeHs(val) {
				this.page = val
				this.huishouSelect()
			},
			handleSizeChangeLtnr(val) {
				this.limit1 = val
				this.pinglunSelects(this.talkId)
			},
			handleCurrentChangeLtnr(val) {
				this.page1 = val
				this.pinglunSelects(this.talkId)
			},
			handleSizeChangeWdxx(val) {
				this.limit = val
				this.tousuSelect()
			},
			handleCurrentChangeWdxx(val) {
				this.page = val
				this.tousuSelect()
			},
			handleSizeChangeLl(val) {
				this.limit = val
				this.userSelect()
			},
			handleCurrentChangeLl(val) {
				this.page = val
				this.userSelect()
			},
			handleSizeChangeCp(val) {
				this.limit = val
				this.InformationSelect()
			},
			handleCurrentChangeCp(val) {
				this.page = val
				this.InformationSelect()
			},
			
			handleSizeChangeFs(val) {
				this.limit = val
				this.fensiSelect()
			},
			handleCurrentChangeFs(val) {
				this.page = val
				this.fensiSelect()
			},
			handleSizeChangeGz(val) {
				this.limit = val
				this.guanzhuSelect()
			},
			handleCurrentChangeGz(val) {
				this.page = val
				this.guanzhuSelect()
			},
			handleSizeChangeHmd(val) {
				this.limit = val
				this.heimingdanSelect()
			},
			handleCurrentChangeHmd(val) {
				this.page = val
				this.heimingdanSelect()
			},
			handleSizeChangeLtjl(val) {
				this.limit = val
				this.liaotianSelect()
			},
			handleCurrentChangeLtjl(val) {
				this.page = val
				this.liaotianSelect()
			},

			handleSizeChangeJp(val) {
				this.limit = val
				this.jingpaiSelect()
			},
			handleCurrentChangeJp(val) {
				this.page = val
				this.jingpaiSelect()
			},
			
			handleSizeChangeDt(val) {
				this.limit = val
				this.dongtaiSelect()
			},
			handleCurrentChangeDt(val) {
				this.page = val
				this.dongtaiSelect()
			},
			
			handleSizeChangeFb(val) {
				this.limit = val
				this.takeSelect()
			},
			handleCurrentChangeFb(val) {
				this.page = val
				this.takeSelect()
			},
			
			handleSizeChangeTd(val) {
				this.limit = val
				this.tuanduiSelect1()
			},
			handleCurrentChangeTd(val) {
				this.page = val
				this.tuanduiSelect1()
			},
			handleSizeChangeYhq(val) {
				this.limit = val
				this.youhuiquanSelect()
			},
			handleCurrentChangeYhq(val) {
				this.page = val
				this.youhuiquanSelect()
			},
			handleSizeChangeHmd(val) {
				this.limit = val
				this.heimingdanSelect()
			},
			handleCurrentChangeHmd(val) {
				this.page = val
				this.heimingdanSelect()
			},
			timeDate2() {
				this.rechargeSelect()
			},
			
			// 不可提现金额支付
			rechargenone(index) {
				if(index==1){
					this.titles = '信用分'
				}else if(index==3){
					this.titles = '零钱'
				}else{
					this.titles = '金币'
				}
				this.type = ''
				this.money = ''
				this.dialogFormVisible1 = true
			},
			StairNoticeTo1() {
				let userId = this.$route.query.userId
				if (this.type == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择修改类型',
						type: 'warning'
					})
					return
				}
				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入'+this.titles,
						type: 'warning'
					})
					return
				}
				
				if(this.titles == '零钱'){
					this.$http({ 
						url: this.$http.adornUrl('user/addCannotMoney/'+userId+'/'+this.money+'/'+this.type),
						method: 'post',
						data: this.$http.adornData({
							// 'userId':userId,
							// 'type':this.,
							// 'creditScore':this.money
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									
									this.dataSelect()
								}
							})
							this.dialogFormVisible1 = false
						} else {
							this.$message.error(data.msg)
						}
					
					})
					
				}else if(this.titles == '信用分'){
					this.$http({
						url: this.$http.adornUrl('user/updateUserByCreditScore'),
						method: 'post',
						data: this.$http.adornData({
							'userId':userId,
							'type':this.type,
							'creditScore':this.money
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									
									this.dataSelect()
								}
							})
							this.dialogFormVisible1 = false
						} else {
							this.$message.error(data.msg)
						}
					
					})
					
				}else{
					this.$http({
						url: this.$http.adornUrl('user/updateUserByGold'),
						method: 'post',
						data: this.$http.adornData({
							'userId':userId,
							'type':this.type,
							'totalGold':this.money
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '修改成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									
									this.dataSelect()
								}
							})
							this.dialogFormVisible1 = false
						} else {
							this.$message.error(data.msg)
						}
					
					})
				}
				
			},
			StairNoticeTo2() {
				let userId = this.$route.query.userId
				let datas = {}
				datas.userId = userId
				if(this.indexType==4){
					datas.divideScale = this.age
				}else if(this.indexType==5){
					datas.divideTwoScale = this.age
				}else{
					datas.age = this.age
				}
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisible2 = false
							this.dataSelect()
						}
					})
				})
			},
			// 更改状态
			stateChange(userId) {
				this.$confirm(`确定要更改用户状态吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`user/updateUserStatusByUserId?userId=${userId}`),
						method: 'get',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 修改性别
			sexChange(userId, sex) {
				var sexs = 1;
				if (sex == 1) {
					sexs = 2
				}
				if (sex == 2) {
					sexs = 1
				}
				this.$confirm(`确定要更改用户性别吗?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('user/updateUserByUserId'),
						method: 'post',
						data: this.$http.adornData({
							'userId': userId,
							'sex': sexs
						})
					}).then(({
						data
					}) => {
						console.log('data', data)
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					})
				}).catch(() => {})
			},
			ageChange(userId, age) {
				this.indexType = ''
				this.age = age
				this.dialogFormVisible2 = true
			},
			// 获取数据列表
			dataSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl(`user/${userId}`),
					method: 'get',
					params: this.$http.adornParams({
						// 'userId': userId
					})
				}).then(({
					data
				}) => {
					if (data.code === 0) {
						let returnData = data.data
						this.tablenum = returnData
						this.tablemoney = returnData
						if(returnData.userEntity){
							this.tableData = returnData.userEntity
							this.phone = returnData.userEntity.phone
							this.invitationCode = returnData.userEntity.invitationCode
						}
						
					}
				})
			},
			// 获取团队成员
			teamSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/selectInviteByUserIdLists'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableDatamin = returnData
				})
			},
			
			// 我的优惠券
			youhuiquanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					//page=&limit=&userId=&couponType=&status=
					url: this.$http.adornUrl('admin/couponUser/getMyCouponList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'couponType': '',
						'status': '',
						'userId': userId
					})
				}).then(({
					data
				}) => {
					console.log(data)
					this.tableDataLoading = false
					let returnData = data.data
					this.userDataLl = returnData
				})
			},
			// 我的足迹数据
			userSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/selectMyFootprintList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page,
						'pageSize': this.limit,
						'userId': userId,

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					// for (var i in data.data.list) {
					// 	if (data.data.list[i].orderTaking.homepageImg != '') {
					// 		data.data.list[i].homepageImgs = data.data.list[i].orderTaking.homepageImg.split(',')
					// 	}
					// }
					let returnData = data.data
					this.userDataLl = returnData
				})
			},
			// 获取用户提现记录
			withdrawSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('/cash/selectPayDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.withdrawData = returnData
				})
			},
			// 获取钱包明细
			walletSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/queryUserMoneyDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.walletData = returnData
				})
			},
			// 获取支付明细
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info.stockDate
				}
				if (this.startTime == '') {
					this.startTime = this.info2.stockDate2
				}
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRechargeByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'endTime': this.endTime,
						'startTime': this.startTime,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {

						let returnData = data.data
						this.rechargeData = returnData
					}
					if (data.code == 500) {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 2500,
							onClose: () => {
								this.tableDataLoading = false
							}
						})
					}
				})
			},
			// 信用分明细
			walletSelectXyf() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('Details/queryCreditScore'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						// 'classify':5
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.walletData = returnData
				})
			},
			// 金币明细
			walletSelectJb() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/GoldRecords/goldRecordsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						// 'classify':5
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.walletData = returnData
				})
			},
			// 我的发布
			takeSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getMyGoodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						
					})
					
					
					// url: this.$http.adornUrl('admin/nftCollection/getMyReleaseNftList'),
					// method: 'get',
					// params: this.$http.adornParams({
					// 	'page': this.page,
					// 	'limit': this.limit,
					// 	'userId': userId,
					// 	'status': ''
					// })
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].homepageImg) {
							data.data.list[i].homepageImgs = data.data.list[i].homepageImg.split(',')
						}

					}
					let returnData = data.data
					this.takeData = returnData
				})
			},
			// 我的接单
			jiedanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('orders/selectMyTakeOrders'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.jiedanData = returnData
				})
			},
			// 回收订单
			huishouSelect(){
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				if(this.types == 1){
					var buyerId = ''
					var sellerId = userId
				}else{
					var buyerId = userId
					var sellerId = ''
				}
				this.$http({
					url: this.$http.adornUrl('admin/orders/selectTbOrdersListByType'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'sellerId': sellerId,
						'buyerId': buyerId,
						'retrieveType': '',
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.dingdanData = returnData
				})
			},
			// 我的卖出 订单数据
			dingdanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getTbOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types,
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.dingdanData = returnData
				})
			},
			// 我的买入 订单数据
			mairuSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getAppTbOrdersList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.mairuData = returnData
				})
			},
			
			// 实名认证
			autonymSelect() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/userCertification/getUserCertificationList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'userId':userId,
						'realName': '',
						'phone': '',
						'idNumber':'',
						'status':'',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableDataSm = returnData.records[0]
				})
			},
			// 我的收藏/我的想要
			InformationSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getFollowGoodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'classify': this.classify
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.userDataCp = returnData
				})
			},
			// 积分明细
			jingpaiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftBranch/getAuctionList'),
					method: 'get',
					params: this.$http.adornParams({
						'userId': userId,
						'page': this.page,
						'limit': this.limit,
						'type': this.search,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.records) {
						if (data.data.records[i].img) {
							data.data.records[i].imgs = data.data.records[i].img.split(',')
						}
					}
					let returnData = data.data
					this.userDataJp = returnData
				})
			},
			selectJp() {
				this.page = 1
				this.jingpaiSelect()
			},
			
			// 我的访客
			fangkeSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('userBrowse/myVisitor'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.fangkeData = returnData
				})
			},
			// 我的粉丝
			fensiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({ 
					url: this.$http.adornUrl('admin/scFollow/getFanList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page,
						'pageSize': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.fensiData = returnData
				})
			},
			// 我的关注
			guanzhuSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/getFollowList'),
					method: 'get',
					params: this.$http.adornParams({
						'pageNum': this.page,
						'pageSize': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guanzhuData = returnData
				})
			},
			// 我的黑名单
			heimingdanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/selectBlackAllList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.guanzhuData = returnData
				})
			},
			
			// // 关注/取关
			// select(row) {
			// 	let userId = this.$route.query.userId
			// 	this.$http({
			// 		url: this.$http.adornUrl('admin/user/insert?userId=' + userId + '&followUserId=' + row.userId),
			// 		method: 'post',
			// 		params: this.$http.adornParams({})
			// 	}).then(({
			// 		data
			// 	}) => {
			// 		if (data.code == 0) {
			// 			this.$message({
			// 				message: '操作成功',
			// 				type: 'success',
			// 				duration: 1500,
			// 				onClose: () => {
			// 					this.fensiSelect()
			// 					this.guanzhuSelect()
			// 				}
			// 			})
			// 		} else {
			// 			this.$message({
			// 				message: data.msg,
			// 				type: 'warning',
			// 				duration: 1500,
			// 				onClose: () => {}
			// 			})
			// 		}
			// 	})
			// },
			// 取消关注、收藏
			selectShop(row,index) {
				var dataId = ''
				var shopId = ''
				if(index==1){
					dataId = row.dataId
					shopId = ''
				}else{
					dataId = ''
					shopId = row.shopId
				}
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/scFollow/updateFollow'),
					method: 'post',
					params: this.$http.adornParams({
						'type':index,
						'dataId':dataId,
						'shopId':shopId,
						'userId':userId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								if(index==1){
									this.guanzhuSelect()
								}else{
									this.InformationSelect()
								}
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			// 我的聊天会话
			liaotianSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('chat/selectChatConversationPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.liaotianData = returnData;
				})
			},
			// 聊天内容
			complainDetails(row) {
				this.chatConversationId = row.chatConversationId
				this.neirongSelect(this.chatConversationId)
				this.dialogFormVisible4 = true
			},
			// 获取聊天内容列表
			neirongSelect(chatConversationId) {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('chat/selectChatContent'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.limit1,
						'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data;
					this.huihuaData = returnData
				})
			},
			// 我的常用语
			guanjianciSelect() {

				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('message/page/20/' + this.page + '/' + this.limit),
					method: 'get',
					params: this.$http.adornParams({
						// 'page': this.page,
						// 'limit': this.limit,
						// 'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.guanjianciData = returnData
				})
			},
			// 添加关键词
			add() {
				this.title2 = '添加关键词'
				this.contents = ''
				this.guanjianciId = ''
				this.dialogFormVisible3 = true
			},
			// 修改关键词
			updateGjc(row) {
				this.title2 = '修改关键词'
				this.contents = row.content
				this.guanjianciId = row.id
				this.dialogFormVisible3 = true
			},
			addGuanjianci() {
				var datas = {}
				let userId = this.$route.query.userId
				if (this.guanjianciId == '') {
					var url = 'message/add'
					datas.state = 20
					datas.userId = userId
					datas.content = this.contents
				}
				if (this.guanjianciId != '') {
					var url = 'message/update'
					datas.state = 20
					datas.userId = userId
					datas.content = this.contents
					datas.id = this.guanjianciId
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible3 = false
								this.guanjianciSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
				})
			},
			deletes(row) {
				let userId = this.$route.query.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`message/delete/${row.id}`),
						method: 'get',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.guanjianciSelect()
							}
						})
					})
				})
			},
			// 修改自动回复
			msgChange(userId, msg) {
				this.msg = msg
				this.dialogFormVisible5 = true
			},
			// 更改自动回复
			StairNoticeTo3() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': userId,
						'msg': this.msg
					})
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisible5 = false
							this.dataSelect()
						}
					})
				})
			},
			
			// 等级选择事件
			animeDat(state) {
				this.page = 1
				this.tuanduiSelect1()
			},
			// 我的团队收入
			tuanduiSelect1() {
				let userId = this.$route.query.userId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/invite/getUserIncomeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types
						// 'chatConversationId': this.chatConversationId
						// 'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tuanduiData = returnData
				})
			},
			// 我的投诉
			tousuSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('message/selectMessageByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.states,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					for (var i in data.data.list) {
						if (data.data.list[i].image) {
							data.data.list[i].image = data.data.list[i].image.split(',')
						}

					}
					let returnData = data.data;
					this.tousuData = returnData;
				})
			},
			// 我的动态
			dongtaiSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/trends/getMyTrendsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dongtaiData = returnData;
				})
			},
			// 谈论列表
			talkAbout(row) {
				this.talkId = row.talkId
				this.pinglunSelects(row.talkId)
				this.dialogFormVisible4 = true
			},
			// 获取动态评论数据
			pinglunSelects(talkId) {
				let gambitId = this.$route.query.gambitId
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('gambit/selectCommentPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'size': this.limit,
						'talkId': talkId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.pinglunDatas = returnData
				})
			},
			// 删除动态
			advertdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteTalkById`),
						method: 'post',
						params: this.$http.adornParams({
							'talkId': row.talkId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dongtaiSelect()
							}
						})
					})
				})
			},
			// 删除评论
			pldeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`gambit/deleteCommentById`),
						method: 'post',
						params: this.$http.adornParams({
							'commentId': row.commentId
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.pinglunSelects(this.talkId)
							}
						})
					})
				})
			},
			// 我的喜欢
			dianzanSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/user/getMyLikeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page - 1,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dianzanData = returnData;
				})
			},
			// 我的卖出
			pinglunSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftCollection/getMyBusinessNftList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
						'type': this.types,
						'status': ''
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.pinglunData = returnData;
				})
			},
			// 我的打赏
			dashangSelect() {
				this.tableDataLoading1 = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('chat/selectChatConversationPage'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1 - 1,
						'limit': this.limit1,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data;
					this.dashangData = returnData;
				})
			},
			// 空投记录
			yhqSelect() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('admin/nftAirdropRecord/getUserReceiveList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.dashangData = returnData;
				})
			},
			// 消息推送
			magNotice() {
				this.dialogFormVisible = true
			},
			// 消息推送
			magNoticeTo() {
				if (this.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入标题',
						type: 'warning'
					});
					return
				}
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入内容',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('cash/sendMsg'),
					method: 'get',
					params: this.$http.adornParams({
						'title': this.title,
						'content': this.content,
						'phone': this.phone,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					if (data.status == -100) {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.title = ''
								this.content = ''
								this.userSelect()
							}
						})
					}
					if (data.status == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.title = ''
								this.content = ''
								this.userSelect()
							}
						})
					}
				})
			},
			ageChangeU(row) {
				this.inviterCodeU = row.inviterCode
				this.avatarU = row.avatar
				this.userNameU = row.userName
				this.phoneU = row.phone
				this.invitationCodeU = row.invitationCode
				
				this.dialogFormVisibleU = true
			},
			handleAvatarSuccess1(file, fileList) {
				this.avatarU = file.data
			},
			StairNoticeToU() {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
						'userId': userId,
						'inviterCode': this.inviterCodeU,
						'avatar': this.avatarU,
						'userName': this.userNameU,
						'phone': this.phoneU,
						'invitationCode': this.invitationCodeU,
					})
				}).then(({
					data
				}) => {
					console.log('data', data)
					this.$message({
						message: '修改成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dialogFormVisibleU = false
							this.dataSelect()
						}
					})
				})
			},
			ageChangeYj(age, index) {
				this.indexType = index
				this.age = age
				this.dialogFormVisible2 = true
			},
			// 我的黑名单
			// heimingdanSelect() {
			// 	this.tableDataLoading = true
			// 	let userId = this.$route.query.userId
			// 	this.$http({
			// 		url: this.$http.adornUrl('blacklist/selectBlacklist'),
			// 		method: 'get',
			// 		params: this.$http.adornParams({
			// 			'page': this.page,
			// 			'limit': this.limit,
			// 			'userId': userId
			// 		})
			// 	}).then(({
			// 		data
			// 	}) => {
			// 		this.tableDataLoading = false
			// 		let returnData = data.data
			// 		this.heimingdanData = returnData
			// 	})
			// },
			// 拉出黑名单
			selectHmd(byUserId) {
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('blacklist/insertBlacklist'),
					method: 'post',
					params: this.$http.adornParams({
						'userId': userId,
						'byUserId': byUserId
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible8 = false
								this.heimingdanSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}
			
				})
			},
			// 操作日志
			dataSelectCzrz() {
				this.tableDataLoading = true
				let userId = this.$route.query.userId
				this.$http({
					url: this.$http.adornUrl('sys/log/operation/page'),
					method: 'post',
					data: this.$http.adornData({
						'pageNum': this.page,
						'pageSize': this.limit,
						'order': '',
						'orderField': '',
						'userName': '',
						'creatorName': '',
						'status': '',
						'userType': '',
						'userId': userId,
						'_t': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
		},
		mounted() {
			this.dataSelect()
		},
	}
</script>

<style scoped="scoped">
	.detailtabel h2 {
		margin-top: 0;
	}

	.detailtabel .table_main table {
		width: 100%;
	}

	.detailtabel .table_main {
		border: 1px solid #e8e8e8;
	}

	.detailtabel table tr {
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table tr th {
		background-color: #fafafa;
		padding: 16px 24px;
		border-right: 1px solid #e8e8e8;
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table tr td {
		padding: 16px 24px;
		border-right: 1px solid #e8e8e8;
		border-bottom: 1px solid #e8e8e8;
	}

	.detailtabel table th {
		color: rgba(0, 0, 0, .85);
		font-weight: 400;
		font-size: 14px;
		line-height: 1.5;
	}

	.border-rt {
		border-right: none !important;
	}

	.border-bt {
		border-bottom: none !important;
	}
	.el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}
	
	.avatar-uploader {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
		border-color: #409EFF;
		width: 148px;
		height: 148px;
	}
	
	.el-upload:hover {
		border-color: #409EFF;
	}
	
	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 148px;
		height: 148px;
		line-height: 148px;
		text-align: center;
	}
	
	.avatar {
		width: 148px;
		height: 148px;
		display: block;
	}
	
	.el-button+.el-button {
		margin-left: 0 !important;
		margin-top: 5px !important;
	}
</style>