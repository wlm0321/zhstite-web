<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>专家信息维护</title>
<odin:head/>
<script type="text/javascript" src="ExpertInfoMain.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="add" iconCls="iconToolBarBtnAdd"/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:separator />
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="N" alt="true" fn="add" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/expertinfomain/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="ekz040"/>

	<odin:groupBox title="查询条件">
	<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
  	<tr>
  		<odin:select property="aae0441" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo2" 
			url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" width="160" label="医疗机构">		   
   	 		</odin:select>	
   	 	<td><a href=javascript:openQuery2();><font size="2">高级</font></a></td><odin:hidden property="aaz1071"/>
   	 	<td width="50"></td>
		<td align="center"><odin:button text="查询" handler ="getInfo1" /></td>
		<td width="400"></td>
	</tr>
	</table>
	</odin:groupBox>

<odin:gridSelectColJs name="akf001" codeType="AKF001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekc010" codeType="ekc010"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekc011" codeType="ekc011"></odin:gridSelectColJs>
<odin:grid autoFill="false"  property="grid5" title="查询结果" width="768" height="230" rowDbClick="checkItem" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="ekz040" />
	  <odin:gridDataCol name="ekz041" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="akf001" />
	  <odin:gridDataCol name="ekc010" />
	  <odin:gridDataCol name="ekc011" />
	  <odin:gridDataCol name="aka020" />
	  <odin:gridDataCol name="aka021" />
	  <odin:gridDataCol name="aae013" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="ekz040" width="80" />
	  <odin:gridColumn  header="专家姓名"  dataIndex="ekz041" width="80" />
	  <odin:gridColumn  header="" hidden="true" dataIndex="aaz107" width="80"/>
	  <odin:gridColumn  header="医疗机构" dataIndex="aae044" width="120"/>
	  <odin:gridColumn  header="科室" dataIndex="akf001" codeType="AKF001" editor="select" edited="false" width="80"/>
	  <odin:gridColumn  header="职务" codeType="ekc010" dataIndex="ekc010" editor="select" edited="false" width="80"/>
	  <odin:gridColumn  header="职称" codeType="ekc011" dataIndex="ekc011" editor="select" edited="false" width="80"/>
	  <odin:gridColumn  header="拼音助记码"  dataIndex="aka020" width="80"/>
	  <odin:gridColumn  header="五笔助记码"  dataIndex="aka021" width="80"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="120"/>
	</odin:gridColumnModel>	
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>
<odin:groupBox width="98%" title="非常规明细">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:textEdit property="ekz041" label="专家姓名" required="true" size="27" onblur="getAka020()"/>
     <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo3" 
		url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" required="true" tpl="odin.showValueAndFilterCodeFtl" width="160" label="医疗机构">		   
   	 </odin:select>	
   	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td><odin:hidden property="aaz107"/>
     <odin:select property="akf001" codeType="AKF001" label="科室" required="true" size="24"/>
   </tr>
   <tr>
     <odin:select property="ekc010" codeType="ekc010" label="职务" size="24"/>
   	 <odin:select property="ekc011" codeType="ekc011" label="职称" size="24"/>
   	 <td></td>
   	 <odin:textEdit property="aka020" label="拼音助记码" size="27"/>
   </tr>   	 
   <tr>
     <odin:textEdit property="aka021" label="五笔助记码" size="27"/>
	 <odin:textEdit property="aae013" label="备注"  colspan="3" size="27"/>
  </tr>
</table>
</odin:groupBox>

</odin:form>
</odin:base>
</body>
</html>

