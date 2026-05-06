<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>财务数据查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="zipcode.js"></script>

<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>     
		     <odin:dateEdit property="aa" label="结算时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/>
		     <odin:dateEdit property="bb" label="结束时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/> 
         <td colspan="1"></td>
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             <td ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
             <td ><odin:button text="打印<U>D</U>)" handler ="print" /></td>
             
	</table>
</div>

<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>

<odin:gridSelectColJs name="s5" codeType="AAA121" ></odin:gridSelectColJs>
 <odin:gridWithPagingTool  topToolBar="myToolBar1" property="benefitList" autoFill="false" title="邮寄信息" pageSize="50" 
      url="/common/pageQueryAction.do?method=query" width="785" height="500" isFirstLoadData="true"   >

<odin:gridJsonDataModel >
  <odin:gridDataCol name="eac014"/>
  <odin:gridDataCol name="aac003"></odin:gridDataCol>
  <odin:gridDataCol name="eac016" />
  <odin:gridDataCol name="aae119"/>
  <odin:gridDataCol name="eac015" />
   <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="elc007" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
 <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
 <odin:gridColumn  header="金额"  dataIndex="aae119" width="100"/>
 <odin:gridColumn  header="邮编" dataIndex="eac016" width="80"/>
  <odin:gridColumn  header="收款人姓名"  dataIndex="eac014" width="100"/>
  <odin:gridColumn  header="收款人地址"  dataIndex="eac015"  width="150" />
  <odin:gridColumn  header="邮费"  dataIndex="elc007" width="100"  isLast="true"/>
 
  
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>


<script>
	Ext.onReady(function(){		
		 document.all.aa.value=SysParam.sysdate.format('Ymd');
		 document.all.bb.value=SysParam.sysdate.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

