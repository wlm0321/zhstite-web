<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>工伤转退休人员查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="RetirementSearch.js"></script>


 
<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		
		<tr>  
			 <tags:BasicCorpInfoSimple selectSuccess="doChange"/>    
		     <odin:select property="aaa149" label="行业风险类别" codeType="aaa149" size="24" />
		 </tr>	
		<tr>
			<odin:textEdit property="aae002" label="业务年月" />
			 <td colspan="1"></td>
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             <td >
             <odin:button text="查询(<U>Q</U>)" handler ="query" />
             </td><!--
             <td ><odin:button text="打印(<U>Q</U>)" handler ="print" /></td> 
        -->
		</tr>
	</table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>

 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/outpacientverify/SaveAction.do?method=save" method="post">
	
<odin:gridWithPagingTool property="gridKc24" autoFill="false" title="工伤转退休人员信息" pageSize="10" 
      url="/common/pageQueryAction.do?method=query" width="785" height="250" isFirstLoadData="true"   rowDbClick="dorowClick"  >
<odin:gridJsonDataModel id="aaz216" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz216"/>
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aae135"/>
  <odin:gridDataCol name="ala040" />
  <odin:gridDataCol name="alc060" />
  <odin:gridDataCol name="aae019"/>
  <odin:gridDataCol name="eic009"/>
  <odin:gridDataCol name="eia008"/>
  <odin:gridDataCol name="aae013" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
  <odin:gridColumn  hidden="true" header="人员ID"  dataIndex="aac001" />
  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
  <odin:gridColumn  header=" 身份证 "  dataIndex="aae135" width="130"/>
  <odin:gridColumn  header="伤残等级" width="80" dataIndex="ala040" codeType="ala040" />
  <odin:gridColumn  header="护理级别" dataIndex="alc060" codeType="alc060" width="80"/>
  <odin:gridColumn  header="原工伤待遇标准"  dataIndex="aae019" width="80"/>
  <odin:gridColumn  header="原养老待遇标准"  dataIndex="eic009" width="80"/>
  <odin:gridColumn  header="补足差额"  dataIndex="eia008" width="80"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="80" isLast="true"/>
  
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>


</odin:form>
<script>
	Ext.onReady(function(){		
		 document.all.aae002.value=SysParam.sysdate.format('Ym');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

