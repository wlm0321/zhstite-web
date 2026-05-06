<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>生育补发</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="fertilityReissue.js"></script>
<script type="text/javascript" src="getTxxxStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>

</head>
<body>
<odin:base>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected ="doSelect"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/fertilityReissue/SaveAction.do?method=save" method="post">
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz159"/>
<odin:hidden property="aaz001"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aaz002"/>
<odin:hidden property="eaz047"/>
	<odin:toolBar property="myToolBar">
					<odin:fill></odin:fill>
					<odin:buttonForToolBar text="确定" handler="queding" isLast="true"/>
	</odin:toolBar>
<odin:groupBox title="待遇发放信息">
	<odin:gridSelectColJs name="amc026" codeType="AMC026"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc027" codeType="AMC027"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc030" codeType="AMC030"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz313" codeType="AAZ313"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc024" codeType="AMC024"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc031" codeType="AMC031"></odin:gridSelectColJs>	
	<odin:gridSelectColJs name="aka107" codeType="AKA107"></odin:gridSelectColJs>	
	<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac080" codeType="EAC080"></odin:gridSelectColJs>			
	<odin:gridWithPagingTool  property='grid1' title="选择补发待遇项目" height='200' topToolBar="myToolBar"
		width='789' pageSize='500'autoFill='false' url='/common/pageQueryAction.do?method=query'>
		<odin:gridJsonDataModel root='data' totalProperty='totalCount'>
			<odin:gridDataCol name='check' />
			<odin:gridDataCol name='aab001' />
			<odin:gridDataCol name='aab004' />
			<odin:gridDataCol name='aab019' />			
			<odin:gridDataCol name='aaz308' />
			<odin:gridDataCol name='aaz002' />
			<odin:gridDataCol name='aae002' />
			<odin:gridDataCol name='aac001' />
			<odin:gridDataCol name='aaz159' />
			<odin:gridDataCol name='aaz001' />
			<odin:gridDataCol name='aaz217' />
			<odin:gridDataCol name='amc026' />
			<odin:gridDataCol name='amc020' />
			<odin:gridDataCol name='amc021' />
			<odin:gridDataCol name='amc022' />
			<odin:gridDataCol name='amc028' />
			<odin:gridDataCol name='emc001' />
			<odin:gridDataCol name='eac079' />
			<odin:gridDataCol name='eac080' />
			<odin:gridDataCol name='eac081' />
			<odin:gridDataCol name='eac082' />
			<odin:gridDataCol name='emc002' />
			<odin:gridDataCol name='emc003' />
			<odin:gridDataCol name='eac046' />
			<odin:gridDataCol name='syjt' />
			<odin:gridDataCol name='syylf' />
		    <odin:gridDataCol name='jhsyssf' />
			<odin:gridDataCol name='syylf2' />
			<odin:gridDataCol name='aae013' />
			<odin:gridDataCol name='prseno' />
			<odin:gridDataCol name='amc024' />
			<odin:gridDataCol name='aka107' />
			<odin:gridDataCol name='amc027' />
			<odin:gridDataCol name='amc030' />
			<odin:gridDataCol name='aaz313' />
			<odin:gridDataCol name='akb020' />
			<odin:gridDataCol name='amc031' isLast='true'  />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header='selectall' gridName='grid1' dataIndex='check' editor='checkbox' edited='true'/>
			<odin:gridColumn header='事件id' dataIndex='aaz308' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='业务日志id' dataIndex='aaz002' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位编码' dataIndex='aab001' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位名称' dataIndex='aab004' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位类型' dataIndex='aab019' width='80' edited='true' editor="select"  codeType="AAB019"  />
			<odin:gridColumn header='业务期' dataIndex='aae002' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员id' dataIndex='aac001' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员参保关系id' dataIndex='aaz159' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位id' dataIndex='aaz001' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员医疗就诊id' dataIndex='aaz217' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育津贴类别' dataIndex='amc026' width='80' editor="select"  codeType="AMC026" />
			<odin:gridColumn header='生育发生日期' dataIndex='amc020' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育证号' dataIndex='amc021' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='出生证号' dataIndex='amc022' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='胎儿数' dataIndex='amc028' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='前12个月平均缴费基数' dataIndex='emc001' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶社保编号' dataIndex='eac079' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶证件类型' dataIndex='eac080' width='80' editor="select"  codeType="EAC080" />
			<odin:gridColumn header='配偶证件号码' dataIndex='eac081' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶姓名' dataIndex='eac082' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='准生证核发部门' dataIndex='emc002' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='发证日期' dataIndex='emc003' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='支付总额' dataIndex='eac046' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育津贴' dataIndex='syjt' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗费' dataIndex='syylf' width='80' editor='text' edited='true'  />
		    <odin:gridColumn header='计划生育手术费' dataIndex='jhsyssf' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗费2' dataIndex='syylf2' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='备注' dataIndex='aae013' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗类别' dataIndex='amc024' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗费用结算类型' dataIndex='aka107' width='80'editor="select"  codeType="AKA107" />
			<odin:gridColumn header='晚育标志' dataIndex='amc027' width='80'  editor="select"  codeType="AMC027" />
			<odin:gridColumn header='是否符合计生政策' dataIndex='amc030' width='80'  editor="select"  codeType="AMC030" />
			<odin:gridColumn header='单位预算性质' dataIndex='aaz313' width='80' edited='true' editor="select"  codeType="TCQ001" />
			<odin:gridColumn header='医疗机构编号' dataIndex='akb020' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='是否二孩及以上' dataIndex='amc031' width='80' edited='true' isLast='true' editor="select"  codeType="AMC031"  />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{ 'totalCount':0, 'data':[] }
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
</odin:groupBox>	
<table>
<tr>
<td colspan="2">
<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="add"/>
	<odin:buttonForToolBar text="减少" handler="deletegrid" isLast="true" />
</odin:toolBar>
	<odin:gridSelectColJs name="aaa036Name" codeType="SYTZ"></odin:gridSelectColJs>

<odin:editgrid property="benefitList2" title="补发待遇信息" width="789" height="200" autoFill="false" topBarId="btnToolBar" afteredit="tosum">
		<odin:gridDataModel>
		  	<odin:gridDataCol name="aaa036" />
		  	<odin:gridDataCol name="aaa036Name" />
		    <odin:gridDataCol name="benefit" />
		</odin:gridDataModel>
		<odin:gridColumnModel>
		   <odin:gridColumn  header="待遇项目编码"  width ="150"  dataIndex="aaa036" edited="true" hidden="true"/>
		   <odin:gridColumn  header="待遇项目名称"  width ="150"  dataIndex="aaa036Name" editor="select" edited="true" codeType="SYTZ"/>
		  	<odin:gridColumn  header="待遇金额"  width ="110"  dataIndex="benefit"  editor="text" edited="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>	
		</odin:editgrid>
		</td>
		</tr>

	</table>
		<table cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 		<tr>
		<odin:textEdit property="eac046s" label="上次支付总额"></odin:textEdit>
		<odin:textEdit property="eac046" label="本次支付总额"></odin:textEdit>
		<odin:textEdit property="yuany" label="补发原因"></odin:textEdit>
	</tr>
		   				</table>	
		
<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label = "支付方式" codeType="aae145" required ="true"  onchange="aae145Change"/>
		   						<td>
		   							<odin:button handler="getBankAccount" text="获取绑定账号"></odin:button>
		   						</td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   		<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021" label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
<table>
	<tr>
		<td width="100%" valign="top">
			<div id="grid1"></div>
		</td>			
	</tr>
	
</table>
</odin:form>     	   	
</odin:base>
</body>
</html>


