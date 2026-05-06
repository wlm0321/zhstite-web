<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>银企直连/查询联行号</title>
<odin:head/>
<script type="text/javascript" src="QueryJonesLangLasalle.js"></script>
<script type="text/javascript" src="queryProvinceCodeStub.js"></script>
<script type="text/javascript" src="queryCityCodeStub.js"></script>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="查询省行代码"  handler="queryProvince"/>
	<odin:buttonForToolBar  text="查询联行号"  handler="queryUnionBankNo"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/QueryUnionBankNoAction.do?method=queryUnionBankNo" method="post">

 <odin:gridSelectColJs name="provinceCode" codeType="PROVINCECODE"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="bankType" codeType="BANKTYPE"></odin:gridSelectColJs>
  
   <odin:groupBox title="查询条件">
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:select property="provinceCode" data="" label="省名称" size="21" required="true" codeType="provinceCode"  onchange="queryCity"/>
			 <odin:select property="bankType" data="" label="银行名称" size="21" required="true" codeType="bankType"  onchange="queryCity"/>	
		   </tr>
		   <tr>
			 <odin:select property="cityCode" data="" label="市名称" required="true" codeType="CITYCODE"/>
			 <odin:select property="rcuFlag" label="农信银标识" codeType="" data="['0','走农信'],['1','走大小额'],['2','跨行快汇']" size="21" required="true"/>
		   </tr>
	   </table>
  </odin:groupBox>
 
<odin:editgrid property="grid1" autoFill="false" title="联行号列表" width="778" height="400">
<odin:gridJsonDataModel>
    <odin:gridDataCol name="unionBankNo" />
	<odin:gridDataCol name="bankName" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
 	<odin:gridColumn  header="联行号" dataIndex="unionBankNo" width="120" edited="true"  editor="text"/>
	<odin:gridColumn  header="银行名称" dataIndex="bankName" width="380" isLast="true" edited="true"  editor="text"/>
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

