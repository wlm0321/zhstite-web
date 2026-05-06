<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/paymentitemmgmt/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="PaymentItemMgmt.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
 
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增收费项目(<U>N</U>)"  handler="save2"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065" codeType="aka065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:grid property="grid1" autoFill="true" topBarId="myToolBar1" title="收费项目列表" width="768" height="280" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
		<odin:gridDataCol name="eka007" />
		<odin:gridDataCol name="aka110" />
		<odin:gridDataCol name="ake003" />
		<odin:gridDataCol name="aka069" />
		<odin:gridDataCol name="aka065" />
		<odin:gridDataCol name="aka063" />
		<odin:gridDataCol name="aka066" />
		<odin:gridDataCol name="eka006" />
		<odin:gridDataCol name="aae100" />
		<odin:gridDataCol name="eka034" isLast="true"/>                                           
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
		<odin:gridRowNumColumn />
		<odin:gridColumn  header="中心收费编码"  dataIndex="eka007" />
		<odin:gridColumn  header="收费名称" dataIndex="aka110"  />
		<odin:gridColumn  header="收费项目种类" dataIndex="ake003"  editor="select" codeType="ake003"/>
		<odin:gridColumn  header="自负比例" dataIndex="aka069" />
		<odin:gridColumn  header="收费项目等级" dataIndex="aka065"  editor="select" codeType="aka065" />
		<odin:gridColumn  header="收费类别"  dataIndex="aka063"  editor="select" codeType="aka063" />	
		<odin:gridColumn  header="拼音简码" dataIndex="aka066" />
		<odin:gridColumn  header="五笔码" dataIndex="eka006" />
		<odin:gridColumn  header="状态"  dataIndex="aae100" editor="select" codeType="AAE100" />
		<odin:gridColumn hidden="true" header="代码ID" dataIndex="eka034" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>

<table width="98%" >
<tr><td>
<odin:groupBox title="收费项目基本信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <odin:tabLayOut />
     <odin:textEdit property="eka007" label="中心收费编码"   readonly="true"  />
     <odin:textEdit property="aka110" label="收费名称"  onblur="getIme1()"  required="true"/>
   	 <odin:select property="ake003" label="目录类别" required="true" codeType="ake003"/>
   <tr>
    <odin:textEdit property="aka069" label="自负比例"  onchange="valid(this)"  readonly="true" required="true"/>
  
     <odin:select  property="aka065" label="自付分类" codeType="aka065" onchange="getAka065"  required="true"/>
   
    <odin:select property="aka063" label="费用类别"  codeType="aka063"  filter="aaa102 not in( 400)" required="true"/>   
   </tr>
   <tr>
   	  <odin:textEdit property="aka066" label="拼音简码" readonly="true" required="true"/>
       <odin:textEdit property="eka006" label="五笔码"  readonly="true"  required="true"/>
   
   <odin:select property="aae100" label="有效标志" required="true"   codeType="aae100"/>
	
<odin:hidden property="eka034"/>
<odin:hidden property="biaoji"/>   
   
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

