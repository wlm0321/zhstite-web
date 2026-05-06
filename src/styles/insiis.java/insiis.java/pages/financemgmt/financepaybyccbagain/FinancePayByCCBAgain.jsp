<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>建行转账失败确认</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="FinancePayByCCBConfirm.js"></script>
<script type="text/javascript" src="getConfirmInfoStub.js"></script>
<style type="text/css">
.redbackgroundcolor {
	background-color: #C4FFFF;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
</head>
<script type="text/javascript" src="FinancePayByCCBAgain.js"></script>
<script type="text/javascript" src="getFailureInfoStub.js"></script>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:buttonForToolBar  text="查询" handler="query" />
	<odin:buttonForToolBar  text="确认" isLast="true" handler="save" />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financepaybyccbagain/SaveAction.do?method=save" method="post">
<table width="100%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
					<tr>
  						<odin:dateEdit property="date" format="Y-m-d" value="<%=date %>" label="支付时间" />
  						<odin:hidden property="ead184"/>
  					</tr>

				</table>
				</odin:groupBox>
			</td>
		</tr>
	</table>
		<odin:gridSelectColJs name="aae117" codeType="AAE117"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead204" codeType="EAD204"></odin:gridSelectColJs>
		<odin:editgrid autoFill="false" property="adc1list"  title="待确认转账信息" width="784" height="280"  >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="ead184" />
				<odin:gridDataCol name="aae136"  />
				<odin:gridDataCol name="aae009"  />
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="eaz106" type="float"/>
				<odin:gridDataCol name="aae117" />
				<odin:gridDataCol name="ead185" />
				<odin:gridDataCol name="eaz110" />
				<odin:gridDataCol name="aae011" />
				<odin:gridDataCol name="aae036" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn/>
			    <odin:gridColumn header="选择" dataIndex="check" width="30"  editor="checkbox" edited="true"/>
				<odin:gridColumn header="受理号"  width="130" dataIndex="ead184" edited="false"/>
				<odin:gridColumn header="开户账号" width="140"  dataIndex="aae010"  edited="false"/>
				<odin:gridColumn header="开户名" width="50"  dataIndex="aae009" edited="false"/>
				<odin:gridColumn header="开户身份证" width="130"  dataIndex="aae010" edited="false"/>
				<odin:gridColumn header="转账金额" width="60" dataIndex="eaz106" edited="false"/>
				<odin:gridColumn header="支付标记" width="80" dataIndex="aae117" editor="select" edited="false" codeType="AAE117"/>
				<odin:gridColumn header="支付时间" width="120" dataIndex="ead185" edited="false" />
				<odin:gridColumn header="失败信息" width="120" dataIndex="eaz110" edited="false" />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011" edited="false"/>
				<odin:gridColumn header="经办时间" width="120" dataIndex="aae036" edited="false" isLast="true"/>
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

