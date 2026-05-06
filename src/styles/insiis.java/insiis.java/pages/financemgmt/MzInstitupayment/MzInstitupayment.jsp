<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>定点医疗机构支付</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="MzInstitupayment.js"></script>
<script type="text/javascript" src="getDataDictionaryStub.js"></script>
<script type="text/javascript" src="getPayParaStub.js"></script>
<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
<script type="text/javascript" src="getDisposablePaymentDetailStub.js"></script>
<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
<script type="text/javascript" src="rollBackStub.js"></script>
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
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="月结算直接支付" handler="snedfinance" />
	<odin:buttonForToolBar  text="年结算直接支付" handler="snedfinance2" />
	<odin:buttonForToolBar  text="支付" handler="start" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form  action="/com/insigma/siis/local/module/financemgmt/MzInstitupayment/SaveInstituPayMentAction.do?method=saveInstituPayMent" method="post">
<div id="test1">
  <table>
  	<tr>
  		<odin:textIconEdit property="aae044" size="24" readonly="true" label="定点机构名称"   required="false" iconClick="openHospitalInfoCommonQuery"></odin:textIconEdit>
  		<odin:hidden property="aaz107"/>
  		<odin:select property="aae117" editor="false" label="支付标记" codeType="AAE117"  value="0" required="false" />
  		<odin:select property="aaa121" editor="false" label="业务类型" onchange="communityBulwarkAccount()" required="false"/>
  	</tr>
  	<tr>
  		<odin:dateEdit property="begin_date" value="<%=date%>" label="经办开始时间" format="Y-m-d" />
  		<odin:dateEdit property="end_date" value="<%=date%>" label="经办结束时间" format="Y-m-d"/>
  		<td width="10"></td>
  		<td align="right" width="158" colspan="10"><odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" title="查询条件" collapsible="true" ></odin:groupBoxNew>
<div id="test2">
  <odin:hidden property="aaa121_s"/>
  	<table>
  		<tr>
  			<odin:select property="ead014" editor="false" label="社保帐户" size="37"   colspan="4" required="true" invalidText="社保帐户不能为空" size="84" />
  		</tr>
  		<tr>
  			<odin:dateEdit property="ead131" label="支付日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="支付日期不能为空" />
  			<odin:select property="ead040" label="支付方式" onchange="changed"  required="true" invalidText="支付方式不能为空" />
  			<odin:textEdit property="eaz052" label="支票号码" />
  		</tr>
  		<tr>
  			<odin:select property="aae008"  label="对方开户银行" editor="false"  codeType="AAE008"   />
  			<odin:textEdit property="aae009" label="对方开户名(支票领款人)" />
  			<odin:textEdit property="aae010" label="对方帐号" />
  			<odin:hidden property="aaaaa"/>
  		</tr>
  		<tr>
  			<table>
  				<tr>
  					<td align="right" width="200"><odin:checkbox property="checked" label="是否汇总"  /></td>
  					<odin:hidden property="flag"/>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td align="right" width="200"><odin:button text="确认支付" handler ="save" /></td>
  					<td width="20"></td>
  					<td align="right" width="40"><odin:button text="取消支付" handler ="cannel" /></td>
  				</tr>
  			</table>
  		</tr>
  	</table> 
  	<table>
	<tr>
		<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="&nbsp&nbsp&nbsp&nbsp&nbsp&nbsp选中:" value="0" readonly="true" size="27" />
		<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="27" />
	</tr>
</table>
 </div>
 <odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="支付确认信息" collapsible="true" ></odin:groupBoxNew>
 <div id="div_grid1"></div> 
 <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="add"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae117" codeType="AAE117"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad11list"  title="财务应付数据" width="784"
			height="280" applyTo="div_grid1" topBarId="myToolBar" >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae002" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="aae145" />
				<odin:gridDataCol name="ead031" type="float" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aaz107" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae117" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="30" dataIndex="check" renderer="onselect" editor="checkbox" edited="true"/>
				<odin:gridColumn id="yes" header="财务应征应付ID" align="center"
					width="30" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="费款所属期" width="35" align="center"
					dataIndex="aae002" hidden="true"/>
				<odin:gridColumn header="医疗服务机构名称" width="65" required="true"
					dataIndex="aae044" />
				<odin:gridColumn header="医疗服务机构ID" width="65" required="true"
					dataIndex="aaz107" hidden="true"/>
				<odin:gridColumn header="支付方式" width="40" required="true" editor="select" 
					edited="false" codeType="AAE145" dataIndex="aae145"  />
				<odin:gridColumn header="应付金额" 
					width="50" align="center" dataIndex="ead031"  />
				<odin:gridColumn header="支付开户银行" width="55"  dataIndex="aae008"/>
				<odin:gridColumn header="支付帐号" width="50"  dataIndex="aae010"  />
				<odin:gridColumn header="支付帐户名称" width="50"  dataIndex="aae009"  />
				<odin:gridColumn header="支付标记" editor="select" edited="false" codeType="AAE117"
					width="50"  dataIndex="aae117"  />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"
					 hidden="true"  />
				<odin:gridColumn header="详细" width="50" dataIndex="ead001"
					 renderer="opsenToDetail" />
				<odin:gridColumn header="财务退回" width="50" dataIndex="ead001"
					renderer="opsenoToRollbackUrl"  isLast="true" />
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

getDataDictionary(MDParam.param1,getDataDictionarySuccess,null);
getCommunityBulwarkAccount(MDParam.param1,getCommunityBulwarkAccountSuccess,null);
getPayPara(MDParam.param1,getPayParaSuccess,null);
document.all.aaa121_s.value = MDParam.param2;
Ext.onReady(function(){			
	setTimeout(Ext.getCmp('mygroupBox2').hide(),100);
	odin.loadDataForSelectStore('ead040','EAD040',1,null);
});
</script>
</body>
</html>
<tags:SysCalControl/>

