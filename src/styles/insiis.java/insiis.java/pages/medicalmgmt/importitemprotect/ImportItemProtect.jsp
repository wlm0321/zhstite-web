<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>进口类项目维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="importItemProtect.js"></script>
<script type="text/javascript" src="startQueryStub.js"></script>
<script type="text/javascript" src="queryCatalogStub.js"></script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill />
	<odin:buttonForToolBar  text="添加进口类项目"  handler="doNew"/>
	<odin:separator/>
	<odin:buttonForToolBar  text="保存" handler="doSave"/>
	<odin:separator/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text=""/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:gridSelectColJs name="aka031" codeType="aka031"></odin:gridSelectColJs>                                              
<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="false" title="医院对应进口类项目列表" width="768" height="350" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="ake003" />
  <odin:gridDataCol name="aaz231" />
  <odin:gridDataCol name="ake001" />
  <odin:gridDataCol name="ake002" />   
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka057" />
  <odin:gridDataCol name="eke006" />   
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aka031" />
  <odin:gridDataCol name="aae013" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="目录类别" dataIndex="ake003" hidden="true" width="80"/>
  <odin:gridColumn  header="社保目录ID" dataIndex="aaz231" width="80"/>
  <odin:gridColumn  header="社保目录编码" dataIndex="ake001" width="80"/>
  <odin:gridColumn  header="社保目录名称" dataIndex="ake002" width="100"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031" width="80"/>
  <odin:gridColumn  header="自负比例" dataIndex="aka057" width="100"/>
  <odin:gridColumn  header="进口类自付比例"  dataIndex="eke006" width="80"/>
  <odin:gridColumn  header="有效标志"  dataIndex="aae100" width="80" editor="select" codeType="aae100" />
  <odin:gridColumn  header="产地类别"  dataIndex="aka031" width="80" editor="select" codeType="aka031" />
  <odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/importitemprotect/UpdateCatalogAction.do?method=updateCatalog">
<table width="98%" >
<tr>
  <td>
<odin:groupBox title="项目列表明细">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
   	 <odin:textEdit property="ake001" label="社保目录编码" readonly="true" size="20"/>
   	 <odin:select property="ake002" displayField="value" minChars="2" onchange="getInfo" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" pageSize="5" editor="true" tpl="odin.showSelectCodeFtl" hideTrigger="true" size="35" required="true" label="社保目录名称"></odin:select>
   	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
   </tr>
   <tr>  
	 <odin:dateEdit property="aae030" required="true" label="开始日期" size="17" onkeydown="doTab(this)" onblur="doTime(this)"/>
	 <odin:dateEdit property="aae031" label="终止日期" onchange="endDate()" onkeydown="doTab(this)" onblur="doAae031(this)"/>
	 <odin:textEdit property="aka057" required="true" label="自负比例" onchange="checkEka023()" size="20"/>	 
   </tr>
   <tr>  
	 <odin:textEdit property="eke006" required="true" label="进口类自付比例" size="20" onchange="checkEka024()"/>
	 <odin:select property="aae100" required="true" label="有效标志" codeType="aae100"/>
	 <odin:select property="aka031" required="true" label="产地类别" codeType="aka031"/> 	
   </tr>
   <tr>
   	 <odin:textEdit property="aae013" label="备注" size="20"/>	 
	 <odin:hidden property="aaz231"/>	
	 <odin:hidden property="ake003"/>
   </tr>
</table>
</odin:groupBox>
    </td>
</tr>	
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		queryLoad();		
	});
</script>
</odin:base>
</body>
</html>

