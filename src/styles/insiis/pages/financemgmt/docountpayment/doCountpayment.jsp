<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>直管人员医疗费用支付清单</title>
<odin:head/>
</head>
<body>
<odin:base>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="doCountpayment.js"></script>

<div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
		<tr>     
		     <odin:dateEdit property="aae036" label="开始时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/> 
		      <odin:dateEdit property="aae036s" label="结束时间" format="Ymd" size="24" required="true"  onchange="doChangeDate(this)"/> 
		     <odin:select property="aae145" label="支付方式"size="24" codeType="aae145" required="false"></odin:select>      
		 	 
        </tr>	
        <tr>
        <td colspan="1"></td>
		 	 <td>   &nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
             <td ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
              <td ><odin:button text="打印(<U>Q</U>)" handler ="print" /></td> 
        </tr>
	</table>
</div>

<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>


 <odin:gridWithPagingTool  topToolBar="myToolBar1" property="benefitList" autoFill="false" title="工伤转退休人员信息" pageSize="50" 
      url="/common/pageQueryAction.do?method=query" width="785" height="500" isFirstLoadData="true"   >

<odin:gridJsonDataModel >
  <odin:gridDataCol name="nm"/>
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae010" />
  <odin:gridDataCol name="ead031" />
  <odin:gridDataCol name="ylf" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 <odin:gridRowNumColumn />
 <odin:gridColumn  header="序号" dataIndex="nm" width="80"/>
  <odin:gridColumn  header="手册号"  dataIndex="eac001" width="120"/>
  <odin:gridColumn  header="信用卡号"  dataIndex="aae010" width="180"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="  报销金额（元）"  countType="sum" dataIndex="ead031"  width="100" />
  <odin:gridColumn  header=" 医疗费"  dataIndex="ylf" width="100"  isLast="true"/>
 
  
</odin:gridColumnModel>
<odin:gridJsonData>
        {'totalCount':0,
	 		'data':[]
			    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>


<script>
	Ext.onReady(function(){		
		 document.all.aae036.value=SysParam.sysdate.format('Ymd');
		 document.all.aae036s.value=SysParam.sysdate.format('Ymd');
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

