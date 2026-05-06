<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>社会化发放支付</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="JgSocializedPayment.js"></script>
<script type="text/javascript" src="getDataDictionaryStub.js"></script>
<script type="text/javascript" src="getCommunityBulwarkAccountStub.js"></script>
<script type="text/javascript" src="getPayParaStub.js"></script>
<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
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
	<odin:buttonForToolBar  text="支付"  handler="start" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/jgsocializedpayment/SaveAction.do?method=save" method="post">
<div id="test1">
  <table>
  	<tr>
  	<odin:hidden property="aae008"/>
  		<!--<odin:select property="aae008"   label="对方开户银行" editor="false"  codeType="AAE008"  colspan="2"/>
  		-->
  		<odin:select property="aaa121"  editor="false" label="业务类型" onchange="communityBulwarkAccount()" colspan="2"/>	
  	</tr>
  		<odin:textEdit property="aae002" label="费款所属期"  colspan="2" required="true"/>
  		<odin:select property="aae117"  value="0" label="支付状态" editor="false"  codeType="AAE117"  colspan="2"/>
  	<tr>
  		
  	</tr>
  	<tr>
  		<td width="100" align="right"></td>
  		<td width="100" align="right"></td>
  		<td width="100" align="right"></td>
  		<td width="100" align="right"></td>
  		<td width="100" align="right"></td>
  		<td width="80" align="right"></td>
  		<td align="right" width="40" colspan="10"><odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<div id="test2">
  <odin:hidden property="aaa121_s"/>
  	<table>
  		<tr>
  			<odin:select property="ead014" editor="false" label="社保帐户" size="37"   colspan="4" required="true" invalidText="社保帐户不能为空" size="80" />
  		</tr>
  		<tr>
  			<odin:dateEdit property="ead131" label="支付日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="支付日期不能为空" colspan="2"/>
  			<odin:select property="ead040" label="支付方式" codeType="EAD040"  required="true" invalidText="支付方式不能为空"  colspan="2"/>
  		</tr>
  		<tr>
  			<table>
  				<tr>
  					<odin:hidden property="flag" value="true"/>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td align="right" width="40"><odin:button text="确认支付" handler ="save" /></td>
  					<td width="20"></td>
  					<td align="right" width="40"><odin:button text="取消支付" handler ="cannel" /></td>
  				</tr>
  			</table>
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
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="支付确认信息" collapsible="true"></odin:groupBoxNew>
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
			height="280" applyTo="div_grid1" topBarId="myToolBar"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae002"  />
				<odin:gridDataCol name="ead031" type="float" />
				<odin:gridDataCol name="aae008"    />
				<odin:gridDataCol name="aae117" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="30" dataIndex="check" editor="checkbox" renderer="onselect" edited="false"/>
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="80" dataIndex="aaa121"  />
				<odin:gridColumn header="费款所属期" width="60" align="center"
					dataIndex="aae002" hidden="true"/>
				<odin:gridColumn header="应付金额" 
					width="50" align="center" dataIndex="ead031"  />
				<odin:gridColumn header="支付开户银行" width="75" dataIndex="aae008"
					editor="select" edited="false" codeType="AAE008" />
				<odin:gridColumn header="支付标记" editor="select" edited="false" codeType="AAE117"
					width="50"  dataIndex="aae117" isLast="true" />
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

