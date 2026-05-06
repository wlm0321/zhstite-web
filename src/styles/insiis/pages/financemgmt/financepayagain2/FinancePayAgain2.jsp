<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>失败支付确认</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="FinancePayAgain2.js"></script>
<script type="text/javascript" src="getFinanceanteDefrayStub.js"></script>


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
	<odin:buttonForToolBar  text="保存"  handler="save" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financepayagain2/SaveAction.do?method=save" method="post">
<div id="test1">
<table>
  	<tr>
  		<tags:BasicCorpInfoSimple   selectFailure="orgSearch"/>
  	</tr>
  	<tr>
  		<odin:hidden property="aac001"/>
  		<odin:select property="aae140" editor="false" label="险种类型" codeType="aae140"/>
  		<odin:select property="aae117" editor="false" label="&nbsp 支付标记" codeType="AAE117"  value="0" colspan="2" />
  	</tr>
  	<tr>
  		<odin:dateEdit property="begin_date" label="经办开始时间" value="<%=date%>" format="Y-m-d" colspan="2" />
  		<odin:dateEdit property="end_date" label="经办结束时间" value="<%=date%>" format="Y-m-d" colspan="2" />
  		<td width="10"></td>
  		<td align="right" width="158" colspan="10">
  		<odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<table>
  	<tr>
  		<odin:hidden property="ead001s"/>
			<odin:textEdit property="aae008" label="对方开户银行" />
  			<odin:textEdit property="aae009" label="对方开户名(支票领款人)"  />
  			<odin:textEdit property="aae010" label="对方帐号" />
  	</tr>
  </table>
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae117" codeType="AAE117"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false" property="ad11list"  title="应付数据" width="784" height="280" topBarId="myToolBar" >
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae002"  />
				<odin:gridDataCol name="aab004"  />
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae145"/>
				<odin:gridDataCol name="ead031" type="float" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae117" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="30" dataIndex="check"  editor="checkbox" renderer="checkChange"/>
				<odin:gridColumn id="yes" header="财务应征应付ID" align="center" width="30" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="人员姓名" width="35" required="true" dataIndex="aac003"  />
				<odin:gridColumn header="应付金额"  width="50" align="center" dataIndex="ead031"  />
				<odin:gridColumn header="业务类型" editor="select" edited="false" codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="费款所属期" width="35" align="center" dataIndex="aae002" hidden="true"/>
				<odin:gridColumn header="人员ID" width="65" required="true" dataIndex="aac001" hidden="true" />
				<odin:gridColumn header="单位ID" width="65" required="true" dataIndex="aaz001"  hidden="true"/>
				<odin:gridColumn header="单位名称" width="65" required="true" dataIndex="aab004" />
				<odin:gridColumn header="支付方式" width="40" required="true" editor="select"  edited="false" codeType="AAE145" dataIndex="aae145"  />
				<odin:gridColumn header="支付开户银行" width="65" dataIndex="aae008" hidden="true" />
				<odin:gridColumn header="支付帐号" width="50"  dataIndex="aae010" hidden="true" />
				<odin:gridColumn header="支付帐户名称" width="50"  dataIndex="aae009" hidden="true" />
				<odin:gridColumn header="业务经办时间" width="50"  dataIndex="aae036" hidden="true" />
				<odin:gridColumn header="标记" editor="select" edited="false" codeType="AAE117"	width="50"  dataIndex="aae117"  />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>		
		</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

