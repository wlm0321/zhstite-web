<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PayForEspOutptVerify.js"></script>
<script type="text/javascript" src="queryEspVerifyStub.js"></script>
<script type="text/javascript" src="queryInfoItemStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/ApplyEspeciallly.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/payforespoutptverify/SaveInfoAction.do?method=saveInfo" method="post">
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="flag"/>

		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>		
		<odin:editgrid sm="checkbox" property="grid" width="768" height="160" rowDbClick="doDbClick1" autoFill="false" title="报销费用信息">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="check" />
		  <odin:gridDataCol name="ekz009" />
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aaz308" />
		  <odin:gridDataCol name="aac003" />
		  <odin:gridDataCol name="akc021" type="float"/>
		  <odin:gridDataCol name="aae001" />	
		  <odin:gridDataCol name="kbje" isLast="true" type="float"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="结算流水号" dataIndex="ekz009" width="100"/>
		  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="100"/>
		  <odin:gridColumn  header="" dataIndex="aac001" hidden="true" width="100"/>
		  <odin:gridColumn  header="" dataIndex="aaz308" hidden="true" width="100"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
		  <odin:gridColumn  header="人员类别" dataIndex="akc021" codeType="AKC021" editor="select" edited="false" width="100"/>
		  <odin:gridColumn  header="年度" dataIndex="aae001" width="100"/>
		  <odin:gridColumn  header="报销金额" dataIndex="elc007" isLast="true" width="100"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
						{
					        data:[]
					    }
		</odin:gridJsonData>		
		</odin:editgrid>
		
		<odin:editgrid property="grid3" width="768" height="180" rowDbClick="doDbClick" autoFill="false" title="费用明细">
		<odin:gridDataModel>  
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aaz216" />
		  <odin:gridDataCol name="aaz107" />
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="akb081" type="float"/>
		  <odin:gridDataCol name="akc264" type="float"/>
		  <odin:gridDataCol name="ake034" type="float"/>
		  <odin:gridDataCol name="akb067" type="float"/>
		  <odin:gridDataCol name="kbje" type="float"/> 
		  <odin:gridDataCol name="dyzx" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="就诊号" dataIndex="aaz217" width="100"/>
		  <odin:gridColumn  header="" hidden="true" dataIndex="aaz216" width="100"/>
		  <odin:gridColumn  header="医院编号" dataIndex="aaz107" width="80"/>
		  <odin:gridColumn  header="就诊结算日期" dataIndex="ake010" width="80"/>
		  <odin:gridColumn  header="费用总额" dataIndex="akb081" width="80"/>
		  <odin:gridColumn  header="可报费用" dataIndex="akc264" width="80"/>
		  <odin:gridColumn  header="卡付金额" dataIndex="ake034" width="80"/>
		  <odin:gridColumn  header="现金支付" dataIndex="akb067" width="80"/>
		  <odin:gridColumn  header="可报金额" dataIndex="kbje" width="80"/>
		  <odin:gridColumn  header="对应中心结算单号" dataIndex="dyzx" isLast="true" width="100"/>		
		</odin:gridColumnModel>
		<odin:gridJsonData>
						{
					        data:[]
					    }
		</odin:gridJsonData>		
		</odin:editgrid>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="审核通过" handler ="green1" /></td>   
    <td width="40"><odin:button text="审核不通过" handler ="red1" /></td>
   </tr>
</table> 
</odin:form>
</odin:base>
</body>
</html>

