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
<script type="text/javascript" src="selectpayed.js"></script>

<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>     
		     <odin:dateEdit property="aa" label="开始时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/>
		     <odin:dateEdit property="bb" label="结束时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/> 
         <td colspan="1"></td>
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             <td ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
             
	</table>
</div>

<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>

<odin:gridSelectColJs name="s5" codeType="AAA121" ></odin:gridSelectColJs>
 <odin:gridWithPagingTool  topToolBar="myToolBar1" property="benefitList" autoFill="false" title="医保财务信息" pageSize="50" 
      url="/common/pageQueryAction.do?method=query" width="785" height="500" isFirstLoadData="true"   >

<odin:gridJsonDataModel >
  <odin:gridDataCol name="nm"/>
  <odin:gridDataCol name="s5"></odin:gridDataCol>
  <odin:gridDataCol name="s1" />
  <odin:gridDataCol name="s2"/>
  <odin:gridDataCol name="s3" />
  <odin:gridDataCol name="s4" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
 <odin:gridColumn  header="序号" dataIndex="nm" hidden="true" width="80"/>
 <odin:gridColumn  header="业务类型" editor="select" edited="false" codeType="AAA121" dataIndex="s5" width="100"/>
 <odin:gridColumn  header="已支付人数" dataIndex="s1" width="80"/>
  <odin:gridColumn  header="已支付金额"  dataIndex="s2" width="120"/>
  <odin:gridColumn  header="未支付人数"  dataIndex="s3"  width="100" />
  <odin:gridColumn  header="未支付金额"  dataIndex="s4" width="100"  isLast="true"/>
 
  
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

