<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>自主征收到账</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="FundEntryBackPay1.js"></script>
<script type="text/javascript" src="getAutonomousAccountDataStub.js"></script>
<script type="text/javascript" src="getAccountDTOStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

<style type="text/css">
.redbackgroundcolor {
	background-color: #C4FFFF;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(s.getSysdate());
%>
<odin:base>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="支付"  handler="save" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<div id="test1">
<table>
  	<tr>
  		<odin:hidden property="aac001"/>
  		<tags:BasicCorpInfoSimple   selectFailure="orgSearch"/>
  		<td align="right" width="234" colspan="10"><odin:button text="查询" handler ="query" />
  		
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/fundentrybackpay/SaveAction.do?method=save" method="post">
<div id="test2">
<odin:hidden property="aaa121"/>
  	<table>
  		<tr>
  			<odin:select property="ead014" editor="false" label="社保帐户" size="37" colspan="4" required="true"  data="['741','嘉兴市社会保障事务中心（社会保障基金支出）(1204060029000005975)'],['742','嘉兴市社会保障事务中心(社会保障基金支出)(1204060029000005975)']" size="80" />
  			<odin:textEdit property="aae013" label="备注"></odin:textEdit>
  		</tr>
  		<tr>
  			<odin:dateEdit property="ead131" label="支付日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="支付日期不能为空" />
  			<odin:select property="ead040" label="支付方式"  codeType="EAD040"  required="true"  value="103" />
  		</tr>
  		<tr>
  			<odin:textEdit property="aae008" label="对方开户银行" />
  			<odin:textEdit property="aae009" label="对方开户名"  />
  			<odin:textEdit property="aae010" label="对方帐号" />
  		</tr>
  		
  	</table> 
  	<table>
		<tr>
			<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="选中:" value="0" readonly="true" size="25" />
			<td width="100"></td>
			<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="25" />
		</tr>
	</table>
</div>
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="确认信息" collapsible="true"></odin:groupBoxNew>
<div id="div_grid1"></div>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>   
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false" topBarId="myToolBar"
			property="ad10list"  title="财务应征数据" width="784"
			height="280" applyTo="div_grid1" rowDbClick="showDetails"  >
			<odin:gridJsonDataModel id="id" root="data" 
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="aae002"/>
				<odin:gridDataCol name="aaz001"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aab004"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aaa121"/>
				<odin:gridDataCol name="aab033"/>
				<odin:gridDataCol name="aae020"/>
				<odin:gridDataCol name="aae022"/>
				<odin:gridDataCol name="aae024"/>
				<odin:gridDataCol name="aae026"/>
				<odin:gridDataCol name="aae028"/>
				<odin:gridDataCol name="ead168"/>
				<odin:gridDataCol name="ead169"/>
				<odin:gridDataCol name="ead136"/>
				<odin:gridDataCol name="aae017"/>
				<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="aae036" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="30" dataIndex="check" renderer="onselect" editor="checkbox" edited="false" />
				<odin:gridColumn id="yes" header="财务应征应付ID" align="center"
					width="30" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="费款所属期" width="55" align="center"
					dataIndex="aae002" />
				<odin:gridColumn header="组织ID" width="35" required="true"
					dataIndex="aaz001" hidden="true" />
				<odin:gridColumn header="人员ID" width="35" required="true"
					dataIndex="aac001"  hidden="true"/>
				<odin:gridColumn header="单位名称" width="65" required="true"
					dataIndex="aab004" renderer="renderDigest"/>
				<odin:gridColumn header="人员姓名" width="45" required="true"
					dataIndex="aac003"  renderer="renderDigest"/>
				<odin:gridColumn header="险种类型" editor="select" edited="false"
					codeType="AAE140" width="50" dataIndex="aae140"  />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="征收方式" editor="select" edited="false"
					codeType="AAB033" width="50" dataIndex="aab033" hidden="true" />
				<odin:gridColumn header="单位应缴总额" 
					width="50" align="center" dataIndex="aae020" hidden="true" />
				<odin:gridColumn header="个人应缴总额" 
					width="50" align="center" dataIndex="aae022" hidden="true" />
				<odin:gridColumn header="财政拨款总额" 
					width="50" align="center" dataIndex="aae024" hidden="true" />
				<odin:gridColumn header="其他来源一应征总额" 
					width="50" align="center" dataIndex="aae026" hidden="true" />
				<odin:gridColumn header="其他来源二应征总额" 
					width="50" align="center" dataIndex="aae028" hidden="true" />
				<odin:gridColumn header="社保应征总额" 
					width="50" align="center" dataIndex="ead168" />
				<odin:gridColumn header="地税应征总额" 
					width="50" align="center" dataIndex="ead169" />
				<odin:gridColumn header="到账状态" editor="select" edited="false"
					codeType="EAD136" width="50" dataIndex="ead136" hidden="true" />
				<odin:gridColumn header="核销标志" editor="select" edited="false"
					codeType="AAE017" width="50" dataIndex="aae017" hidden="true" />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"/>
				<odin:gridColumn header="经办时间" width="50" dataIndex="aae036" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
		
	if(MDParam.param1=="10,11"){
		//odin.setSelectValue('ead014','741');
		odin.loadDataForSelectStore('ead014','EAD014',null," aaa102 in (741,842,862) ");
	}else if(MDParam.param1=="20"){
		odin.setSelectValue('ead014','742');
	}
	document.all.aaa121.value =  MDParam.param2;
	
});
</script>
</body>
</html>
<tags:SysCalControl/>

