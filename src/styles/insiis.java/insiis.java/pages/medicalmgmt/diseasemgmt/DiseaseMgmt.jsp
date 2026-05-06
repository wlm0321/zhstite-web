<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="findEspecialInfoStub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="DiseaseMgmt.js"></script>
<script type="text/javascript" src="validAka020Stub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:separator/>
	<odin:buttonForToolBar  text="新增(<U>N</U>)"  handler="save2"/>
	<odin:separator/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query2"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/diseasemgmt/SaveAction.do?method=save" method="post">
<odin:groupBox title="查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>   
	 <odin:textEdit property="saka121" label="疾病名称"    /> 
      <odin:textEdit property="saka020" label="拼音简码" size="15" /> 
      <odin:textEdit property="saka021" label="五笔简码"  size="15" /> 
    </tr>
    <tr>
      <odin:select property="saae013" label="诊断类别" data="['恶性肿瘤','恶性肿瘤']"  size="17"/>
      <odin:select property="saae100" label="状态" codeType="aae100"  size="10" />
      <odin:dateEdit property="aae030_1" label="有效时间点" onkeydown="doTab(this)" onblur="doTime(this)" size="15" />
      <td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query2" /></td>
   </tr>
</table>
</odin:groupBox> 

<odin:gridSelectColJs name="aka122" codeType="AKA122"></odin:gridSelectColJs>

<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
     <odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:editgrid property="grid1" topBarId="myToolBar1" bbarId="pagetoolbar"  title="疾病明细"   width="784" height="240" rowDbClick="doDbClick" autoFill="false"  pageSize="100" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >

 
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aka120" />
  <odin:gridDataCol name="aka121" />
  <odin:gridDataCol name="aka062" />
  <odin:gridDataCol name="aka122" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka020" />
  <odin:gridDataCol name="aka021" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="aaz164" />
  <odin:gridDataCol name="aka035" />	
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
 <odin:gridRowNumColumn />
  <odin:gridColumn  header="疾病编码" dataIndex="aka120" width="80"/>
  <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="160"/>
  <odin:gridColumn  header="英文名" hidden="true" dataIndex="aka062" width="100"/>
  <odin:gridColumn  header="疾病分类" editor="select" codeType="AKA122" hidden="true" dataIndex="aka122" width="80"/>
 
  <odin:gridColumn  header="拼音简码" dataIndex="aka020" width="80"/>
  <odin:gridColumn  header="五笔简码" dataIndex="aka021" width="80"/>
  <odin:gridColumn  header="生效时间" dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="80"/>
  
  <odin:gridColumn  header="有效标志" dataIndex="aae100" editor="select" codeType="AAE100" edited="false" width="80"/>
  <odin:gridColumn  hidden="true" header="病种目录ID" dataIndex="aaz164" width="80"/>
  <odin:gridColumn  hidden="true" header="特殊病种编码" dataIndex="aka035" width="80"/>
  <odin:gridColumn  header="诊断类别" dataIndex="aae013" isLast="true" width="160"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:editgrid>

<odin:groupBox title="疾病档案">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="aka120" label="疾病编码" required="true"  onchange="valid_Aka120()" size="20"/>  
	 <odin:textEdit property="aka121" required="true" label="疾病名称" onblur="getIme1()" size="20"/>
	   <odin:textEdit property="aka020" label="拼音简码" readonly="true" size="20"/>
   </tr>
   <tr>  
    <odin:textEdit property="aka021" label="五笔简码" readonly="true" size="20"/>	
     <odin:dateEdit property="aae030" required="true" label="开始日期" onkeydown="doTab(this)"  size="17"/>	
     <odin:dateEdit property="aae031" label="终止日期"  onkeydown="doTab(this)" onblur="doAae031(this)"   size="17"/>   
		 
   </tr>   	 
   <tr>   
      <odin:hidden property="aka035" /> 
       <odin:hidden property="aka122" /> 
     
      <odin:select property="aae100" required="true" label="有效标志" codeType="AAE100" size="17"/>
      <odin:select property="aae013" label="诊断类别" data="['恶性肿瘤','恶性肿瘤']"  size="17"/>
     
   </tr>
   <tr>  
    
     <odin:hidden property="aaz164"/>
     <odin:hidden property="biaoji"/>
   </tr>
</table>
</odin:groupBox>  
</odin:form>
</odin:base>


</body>
</html>

