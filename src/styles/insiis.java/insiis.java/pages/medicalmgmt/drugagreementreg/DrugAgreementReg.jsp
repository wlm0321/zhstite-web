<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品协议登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="DrugAgreementReg.js"></script>
<script type="text/javascript" src="checkDrugStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:separator/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form  action="/com/insigma/siis/local/module/medicalmgmt/drugagreementreg/SaveAction.do?method=save" method="post">
<odin:hidden property="ekb067"/>
<odin:hidden property="aaz107"/>
<odin:groupBox title="查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>   
	 <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo"    onblur="oncle(this)"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="20"   label="定点医疗机构">		   
   	 </odin:select>	
   	 <td>&nbsp;&nbsp;<a href=javascript:openQuery();><font size="1">高级</font></a></td>
	 <odin:dateEdit property="aae030" label="生效时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="21"/>	      
     <odin:dateEdit property="aae031" label="失效时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="21"/>	
   </tr>
   <tr>
   <odin:select property="aaz231" codeType="AAZ232" label="药品"  required="true" size="57"  colspan="7" />
   </tr>
</table>
</odin:groupBox> 


<odin:gridSelectColJs name="aaz107" codeType="akb020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz231" codeType="AAZ231"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="登记明细信息"  rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="ekb067" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" /> 
  <odin:gridDataCol name="aaz107" /> 
  <odin:gridDataCol name="aae0441" />
  <odin:gridDataCol name="aaz231" isLast="true"/> //定点机构ID

</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="登记流水号" dataIndex="ekb067" hidden="true" width="100"/> 
   <odin:gridColumn  header="生效时间"   dataIndex="aae030" width="100"/>
   <odin:gridColumn  header="失效时间"   dataIndex="aae031" width="100"/>
   <odin:gridColumn  header="就诊医院 id " dataIndex="aaz107"   width="120" />
   <odin:gridColumn  header="就诊医院1" dataIndex="aae0441"  width="160" />
   <odin:gridColumn  header="药品" dataIndex="aaz231"   codeType="aaz232"  editor="select" width="160" isLast="true"/>  
 
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   

</odin:form>
</odin:base>
</body>
</html>

