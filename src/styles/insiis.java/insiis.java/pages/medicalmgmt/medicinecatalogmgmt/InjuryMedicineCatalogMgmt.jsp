<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<tags:BasicExcelReadAndExp/>
<script type="text/javascript" src="InjuryMedicineCatalogMgmt.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="doAdd" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="doAdd" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%" >
<tr><td>
<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <odin:textEdit property="sake001" label="项目编码" />  
	 <odin:textEdit property="sake002" label="药品商品名" />
	 <odin:textEdit property="saka061" label="药品通用名" />	
	 
   </tr>
   <tr> 
   	 <odin:textEdit property="saka020" label="拼音简码" />  
	 <odin:textEdit property="saka021" label="五笔简码"/> 
	 <odin:select property="saka065" label="自付分类" codeType="AKA065" />    
   </tr> 
   <tr>	
      <odin:select property="aka022" label="医保工伤标志" codeType="aka022" /> 
   	  <td colspan="3"></td>		     		
      <td align="left"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
   </tr>	
</table>
</odin:groupBox>
</td>
</tr>
</table>


<odin:window id="window" width="750" height="450" title="药品明细" src="/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp"></odin:window>
<odin:gridSelectColJs name="aka065" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake004" codeType="AKE004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke001" codeType="EKE001"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyExcel" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="查询结果" isFirstLoadData="false" rowDbClick="doRDbClick" autoFill="false" forceNoScroll="false" 
	  width="768" height="350" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="ake002" />
	  <odin:gridDataCol name="aka061" />
	  <odin:gridDataCol name="aka020" />
	  <odin:gridDataCol name="aka021" />
	  <odin:gridDataCol name="aka065" />
	  <odin:gridDataCol name="aka070" />
	  <odin:gridDataCol name="aka074" />
	  <odin:gridDataCol name="aka052" />
	  <odin:gridDataCol name="aka068" />
	  <odin:gridDataCol name="ake004" />
	  <odin:gridDataCol name="eke001" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="eke003" />
	  <odin:gridDataCol name="eke004" />
	  <odin:gridDataCol name="eke005" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae036" />	
	  <odin:gridDataCol name="aaz231" />
	  <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="60"/>
	  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="60"/>
	  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="80"/>
	  <odin:gridColumn  header="商品名" dataIndex="ake002" width="100"/>
	  <odin:gridColumn  header="通用名" dataIndex="aka061" width="100"/>
	  <odin:gridColumn  header="拼音简码" dataIndex="aka020" width="60"/>
	  <odin:gridColumn  header="五笔助记码" dataIndex="aka021" width="60"/>  
	  <odin:gridColumn  header="自付分类" dataIndex="aka065" codeType="AKA065" editor="select" width="60"/>
	  <odin:gridColumn  header="剂型" dataIndex="aka070" width="60"/>
	  <odin:gridColumn  header="规格" dataIndex="aka074" width="60"/>
	  <odin:gridColumn  header="单位" dataIndex="aka052" width="60"/>
	  <odin:gridColumn  header="标准价格" dataIndex="aka068" width="60"/>
	  <odin:gridColumn  header="生产地类别" dataIndex="ake004" codeType="AKE004" editor="select" width="60"/>
	  <odin:gridColumn  header="药品产地" dataIndex="eke001" codeType="EKE001" editor="select" width="60"/>
	  <odin:gridColumn  header="有效标志" dataIndex="aae100" codeType="AAE100" editor="select" width="60"/>
	  <odin:gridColumn  header="用法" dataIndex="eke003" width="60"/>
	  <odin:gridColumn  header="使用频次" dataIndex="eke004" width="60"/>
	  <odin:gridColumn  header="批准文号" dataIndex="eke005" width="60"/>
	  <odin:gridColumn  header="经办人" dataIndex="aae011" width="60"/>
	  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="60"/>
	  <odin:gridColumn  header="社保目录ID" hidden="true" dataIndex="aaz231" width="60"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" width="60" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>			
</odin:gridWithPagingTool>

</odin:base>
</body>
</html>

