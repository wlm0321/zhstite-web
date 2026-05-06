<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>老工伤支付清单</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="oldinjurymgmt.js"></script>

<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>     
		     <odin:dateEdit property="aa" label="开始时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/>
		     <odin:dateEdit property="bb" label="结束时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/> 
         <td colspan="1"></td>
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             <td ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
              <td ><odin:button text="打印(<U>Q</U>)" handler ="print" /></td> 
	</table>
</div>

<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>


 <odin:gridWithPagingTool  topToolBar="myToolBar1" property="benefitList" autoFill="false" title="工伤转退休人员信息" pageSize="50" 
      url="/common/pageQueryAction.do?method=query" width="785" height="500" isFirstLoadData="true"   >

<odin:gridJsonDataModel >
  <odin:gridDataCol name="nm"/>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="ead031" />
  <odin:gridDataCol name="jssj" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
 <odin:gridColumn  header="序号" dataIndex="nm" width="80"/>
 <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="手册号"  dataIndex="eac001" width="120"/>
  <odin:gridColumn  header="  报销金额（元）"  countType="sum" dataIndex="ead031"  width="100" />
  <odin:gridColumn  header=" 结算时间"  dataIndex="jssj" width="100"  isLast="true"/>
 
  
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

