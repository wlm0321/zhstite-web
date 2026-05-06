<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
  <title>限制类项目维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="LimitedItemMgmt.js"></script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill />
	<odin:buttonForToolBar  text="添加限制类项目(<U>N</U>)"  handler="save2"/>
	<odin:separator/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="save1"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/limiteditemmgmt/SaveAction.do?method=save" method="post">
<br>
<br>    
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eka018" codeType="EKA018"></odin:gridSelectColJs>                                         
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:grid property="grid1" autoFill="false" topBarId="myToolBar1" title="医院对应限制类项目列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz231" />
  
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="eka018" />
  <odin:gridDataCol name="eke013" />
  <odin:gridDataCol name="ake001" />
  <odin:gridDataCol name="ake002" />   
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka057" />
  <odin:gridDataCol name="eke039" />
  <odin:gridDataCol name="eke040" />
  
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aaz256" />
  <odin:gridDataCol name="aae013" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="社保目录ID" dataIndex="aaz235" hidden="true" width="80"/>
  
    <odin:gridColumn  header="险种" dataIndex="eae020" editor="select" hidden="true" codeType="eae020"  width="80"/>
  
  <odin:gridColumn  header="中心编码" dataIndex="ake001" width="120"/>
  <odin:gridColumn  header="省统一编码" dataIndex="eke013" width="180"/>
  <odin:gridColumn  header="中心名称" dataIndex="ake002" width="180"/>
  <odin:gridColumn  header="人群分类" dataIndex="eka018" editor="select" codeType="eka018"  width="80"/>
 <odin:gridColumn  header="自付比例" dataIndex="aka057" width="100"/>
  <odin:gridColumn  header="生效时间" dataIndex="aae030" width="90"/>
  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="90"/>
 
   <odin:gridColumn  header="拼音编码" dataIndex="eke039" width="100"/>
    <odin:gridColumn  header="五笔编码" dataIndex="eke040" width="100"/>
  
  <odin:gridColumn  header="状态"  dataIndex="aae100" width="80" editor="select" codeType="AAE100" />
  <odin:gridColumn  hidden="true" dataIndex="aaz256" width="80"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr>
  <td>
<odin:groupBox title="项目列表明细">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />

   <tr>
   	 <odin:textEdit property="ake001" label="中心编码" readonly="true" size="20"/>
   	 <odin:select property="aka120" displayField="value" minChars="2" onchange="getInfo"  editor="false"  tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="21" required="true" label="中心名称"></odin:select>
   	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
   	  <odin:select property="eka018"  label="人群分类" size="20" codeType="eka018" required="true"  />
    
   </tr>
   <tr>  
	 <odin:dateEdit property="aae030" required="true" label="生效时间" size="17"/>
	 <odin:dateEdit property="aae031" label="失效时间" onchange="endDate()" size="17"/>
	<td></td>
	 <odin:textEdit property="aka057" label="自付比例" required="true"   onchange="checkAka057()" size="21"/>	
	
	
   </tr>
   <tr>  
	
	 
	  <odin:textEdit property="aae013" label="备注" colspan="5" size="64"/>	 	
   </tr>
   <tr>  
	 <odin:hidden property="eae020" value="20"/>	
	  <odin:hidden property="aaz235"/>	
	 <odin:hidden property="ake002"/>	
	 <odin:hidden property="aae100" value="1"/>	
   </tr>
</table>
</odin:groupBox>
    </td>
</tr>	
</table>

</odin:form> 
<script>
	Ext.onReady(function(){
	 
		query2();		
	});
</script>
</odin:base>
</body>
</html>

