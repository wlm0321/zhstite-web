<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>报销费用明细</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="getReimburseStub.js"></script>
<script type="text/javascript" src="ReimburseDetail.js"></script>
</head>
<body>
<%
	String eaz024 = request.getParameter("eaz024");
%>
<br>
<odin:base>
		<odin:hidden property="eaz024" value="<%=eaz024%>"/>
	<odin:tab id="tab" width="100%" height='530'>
   <odin:tabModel>
       <odin:tabItem title="就诊信息" id="tab1" isLast="true"></odin:tabItem>
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
  
</odin:tab>
        <odin:gridSelectColJs name="akc021" codeType="akc021" ></odin:gridSelectColJs>  
		<odin:editgrid property="grid2" autoFill="false" width="780" height="480" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aaz216" />
		  <odin:gridDataCol name="aaz208" />
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aac003" /> 
		  <odin:gridDataCol name="akc021" /> 
		  <odin:gridDataCol name="akb081" type="float"/>
		  <odin:gridDataCol name="ake034" type="float"/>
		  <odin:gridDataCol name="ake039" type="float"/>
		  <odin:gridDataCol name="ake035" type="float"/>
		  <odin:gridDataCol name="ake029" type="float"/>
		  <odin:gridDataCol name="ake024" type="float"/>
		  <odin:gridDataCol name="ake043" type="float"/>
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031"/>
		  <odin:gridDataCol name="aae044" />
		  <odin:gridDataCol name="aaz107" />
		  <odin:gridDataCol name="ake021" />
		  <odin:gridDataCol name="ake023" />
		  <odin:gridDataCol name="ekc004"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />	
		  <odin:gridColumn  header="就诊事件ID"  dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="结算号"  dataIndex="aaz216" width="80"/>
		  <odin:gridColumn  header="人员医疗保险待遇支付台账ID"  dataIndex="aaz208" hidden="true"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="aac001" width="60"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
		  <odin:gridColumn  header="待遇类别" codeType="akc021" editor="select" edited="false" dataIndex="akc021" width="80"/>
		  <odin:gridColumn  header="费用总额" dataIndex="akb081" width="80"/>
		  <odin:gridColumn  header="卡付金额" dataIndex="ake034" width="80"/>
		  <odin:gridColumn  header="统筹支付" dataIndex="ake039" width="80"/>
		  <odin:gridColumn  header="补助支付" dataIndex="ake035" width="80"/>
		  <odin:gridColumn  header="大额救助支付" dataIndex="ake029" width="80"/>
		  <odin:gridColumn  header="劳模补助支付" dataIndex="eke024" width="80"/>
		  <odin:gridColumn  header="专项基金支付" dataIndex="ake043" width="80"/>
		  <odin:gridColumn  header="入院日期"  dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="出院日期"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="100"/>
		  <odin:gridColumn  header="就诊医院ID"  dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="诊断医生"  dataIndex="ake021" width="80"/>
		  <odin:gridColumn  header="在院科室"  dataIndex="ake023" width="80"/>
		  <odin:gridColumn header="诊断疾病"  dataIndex="ekc004" width="80" isLast="true"/> 
		</odin:gridColumnModel>
		<odin:griddata>
		         {data:[]
			    }
		</odin:griddata>		
		</odin:editgrid>

</odin:base>
<script type="text/javascript">
	var qemDTO ={};
	qemDTO.eaz024 = document.all.eaz024.value;
	getReimburse(qemDTO,itemQuerySuccess,null);
</script>
</body>
</html>

