<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>基金财务建行支付</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="FinancePayByCCB.js"></script>
<script type="text/javascript" src="getDataDictionaryStub.js"></script>
<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
<script type="text/javascript" src="getPerBankAccountDTOStub.js"></script>
<script type="text/javascript" src="rollBackStub.js"></script>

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
	<odin:buttonForToolBar  text="支付"  handler="start" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financepaybyccb/SaveAction.do?method=save" method="post">
<div id="test1">
<table>
  	<tr>
  		<odin:hidden property="aac001"/>
  		<odin:hidden property="aae140"/>
  		<tags:BasicCorpInfoSimple   selectFailure="orgSearch"/>
  		
  	</tr>
  	<tr>
  		<odin:select property="aaa121" editor="false" label="业务类型"  colspan="2"/>
  		<odin:select property="aae117" editor="false" label="支付标记" codeType="AAE117"  value="0" colspan="2" />
  		<odin:select property="ccbflag" label="一次性支付" data="['0','否'],['1','是']" value="0"></odin:select>
  	</tr>
  	<tr>
  		<odin:dateEdit property="begin_date" label="经办开始时间" value="<%=date%>" format="Y-m-d" colspan="2"/>
  		<odin:dateEdit property="end_date" label="经办结束时间" value="<%=date%>" format="Y-m-d" colspan="2"/>
  		<td width="10"></td>
  		<td align="right" width="40" colspan="10"><odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<div id="test2">
  	<table>
  		<tr>
  			<odin:select property="ead202" label="建行支付方式" onchange="changed" required="true" codeType="EAD202" />
  			<odin:textEdit property="aac003" label="领款人姓名" readonly="true" />
  			<odin:textEdit property="aae136" label="领款人身份证" readonly="true" />
  		</tr>
  		<tr>
  			<odin:select property="aae008" label="开户银行" codeType="AAE008"  value="3000" readonly="true"/>
  			<odin:textEdit property="aae009" label="开户名" readonly="true" />
  			<odin:textEdit property="aae010" label="开户帐号" readonly="true" />
  		</tr>
  		<tr>
  			<table>
  				<tr>
  					<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="选中:" value="0" readonly="true" size="20" />
					<td width="100"></td>
					<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="25" />
  					<td width="100" align="right"></td>
  					<td width="100" align="right"></td>
  					<td align="right" width="40"><odin:button text="确认" handler ="save" /></td>
  					<td width="20"></td>
  					<td align="right" width="40"><odin:button text="取消" handler ="cannel" /></td>
  				</tr>
  			</table>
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
			height="280" applyTo="div_grid1" topBarId="myToolBar" >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae002"  />
				<odin:gridDataCol name="aae044"  />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae145"/>
				<odin:gridDataCol name="ead031" type="float" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae117" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="ccbflag" />
				<odin:gridDataCol name="aae036" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"   width="30" dataIndex="check"  renderer="checkChange"/>
				<odin:gridColumn id="yes" header="财务应征应付ID" align="center"
					width="30" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="人员姓名" width="35" required="true"
					dataIndex="aac003"  />
				<odin:gridColumn header="应付金额" 
					width="50" align="center" dataIndex="ead031"  />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="费款所属期" width="35" align="center"
					dataIndex="aae002" hidden="true"/>
				<odin:gridColumn header="人员ID" width="65" required="true"
					dataIndex="aac001" hidden="true" />
				<odin:gridColumn header="单位ID" width="65" required="true"
					dataIndex="aaz001"  hidden="true"/>
				<odin:gridColumn header="单位名称" width="65" required="true"
					dataIndex="aae044" />
				<odin:gridColumn header="支付方式" width="40" required="true" editor="select" 
					edited="false" codeType="AAE145" dataIndex="aae145"  />
				<odin:gridColumn header="支付开户银行" width="65" dataIndex="aae008"
					 hidden="true" />
				<odin:gridColumn header="支付帐号" width="50"  dataIndex="aae010" hidden="true" />
				<odin:gridColumn header="支付帐户名称" width="40"  dataIndex="aae009" hidden="true" />
				<odin:gridColumn header="支付标记" editor="select" edited="false" codeType="AAE117"
					width="50"  dataIndex="aae117"  />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"
					 hidden="true"  />
				<odin:gridColumn header="一次性支付" width="40" dataIndex="ccbflag"/>
				<odin:gridColumn header="详细" width="40" dataIndex="ead001"
					 renderer="opsenToDetail" />
				
				<odin:gridColumn header="财务退回" width="40" dataIndex="ead001"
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
Ext.onReady(function(){			
	setTimeout(Ext.getCmp('mygroupBox2').hide(),100);
});

</script>
</body>
</html>
<tags:SysCalControl/>

