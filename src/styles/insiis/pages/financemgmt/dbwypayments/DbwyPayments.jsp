<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>工伤支付</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>
<script type="text/javascript" src="DbwyPayments.js"></script>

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
<odin:form   action="/com/insigma/siis/local/module/financemgmt/dbwypayments/SaveAction.do?method=save" method="post">
<div id="test1">
<table>

   <tr>
  		<odin:textIconEdit property="dis_aaa121" iconClick="open" size="80"  readonly="false" label="业务类型" required="false"  colspan="4" />
  		<odin:hidden property="aaa121" />
  		<odin:hidden property="aaa121_s" />
  		<odin:hidden property="aac001s"/>
  		<odin:hidden property="ezd001s"/>
  	</tr>

  	<tr>
  		<odin:dateEdit property="begin_date" label="经办开始时间" value="<%=date%>" format="Y-m-d" colspan="2" />
  		<odin:dateEdit property="end_date" label="经办结束时间" value="<%=date%>" format="Y-m-d" colspan="2" />
  		<!--<odin:select property="aaa121" label="业务类型" data="['1','生育津贴结算'],['0','其它']" value="0" colspan="2" />-->
  		<!-- ,['2','生育医疗费结算'] 	-->
  	</tr>
  	<tr>
   		<odin:select property="aae117" editor="false" label="&nbsp 支付标记" codeType="AAE117"  value="0" colspan="2" />
  		<odin:select property="aab301"  label="统筹区" codeType="AAB301"  filter="aaa102 in ('330402','330411','330499')" colspan="2" />
  		<td width="10"></td>
  		<td align="right" width="158" colspan="10">
  		<odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件"></odin:groupBoxNew>
<div id="test2"  >
<!--<odin:hidden property="aaa121_s"/>-->
<odin:hidden property="aae036s"/>
<odin:hidden property="ead001s"/>
<odin:hidden property="parm"/>
  	<table>
  		<tr>
  			<odin:select property="ead014" editor="false" label="社保帐户" size="37" colspan="4" required="true"  data="['581','嘉兴市医疗保险服务中心医保基金支出户(231000003593833000008)']" size="80"  />
  			<odin:textEdit property="aae013" label="备注"></odin:textEdit>
  		</tr>
  		<tr>
  			<odin:dateEdit property="ead131" label="支付日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="支付日期不能为空" />
  			<odin:select property="ead040" label="支付方式" onchange="changed" required="true" value="106" codeType="EAD040" />
  			
  		</tr>
  		<tr>
  		 	<table>
  				<tr>
  					<td align="right" width="130"><odin:checkbox property="checked" label="是否汇总"  /></td>
  					<odin:hidden property="flag"/>
  					<td width="100" align="right"></td>
  					<td width="100" align="right">
  					<odin:checkbox property="checkeds" label="是否授权"  /></td>
  					<td width="100" align="right">
  					<odin:textEdit property="ead050" label="支付编号" value="0" readonly="true" required="true"/></td>
  					<odin:hidden property="aae117s"/>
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
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="支付确认信息" collapsible="false"></odin:groupBoxNew>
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
		<odin:editgrid autoFill="true" property="ad11list"  title="财务应付数据" width="784" height="280" applyTo="div_grid1" topBarId="myToolBar" >
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="ead031" type="float" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aab004"  />
				<odin:gridDataCol name="aae008"/>
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="ead001" />
				<odin:gridDataCol name="aae011"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="ad11list" dataIndex="check" checkBoxClick="checkBoxClick"  width="20"  editor="checkbox" edited="true" />
				<odin:gridColumn header="人员姓名" width="35" required="true" dataIndex="aac003"  />
				<odin:gridColumn header="应付金额"  width="50" align="center" dataIndex="ead031"  />
				<odin:gridColumn header="人员ID" width="65" required="true" dataIndex="aac001" hidden="true" />
				<odin:gridColumn header="财务ID" width="65" required="true" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="单位名称" width="65" hidden='true'required="true" dataIndex="aab004" />
				<odin:gridColumn header="业务类型" width="40" required="true" editor="select"  edited="false" codeType="AAA121" dataIndex="aaa121"  />
				<odin:gridColumn header="支付方式" width="40" hidden="true" required="true" editor="select"  edited="false" codeType="AAE145" dataIndex="aae145"  />
				<odin:gridColumn header="支付开户银行" width="65" dataIndex="aae008" hidden="true" />
				<odin:gridColumn header="支付帐号" width="50"  dataIndex="aae010" hidden="true" />
				<odin:gridColumn header="支付帐户名称" width="50"  dataIndex="aae009" isLast="true" />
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
	Ext.getCmp('mygroupBox2').hide();
	
});
</script>
</body>
</html>
<tags:SysCalControl/>

