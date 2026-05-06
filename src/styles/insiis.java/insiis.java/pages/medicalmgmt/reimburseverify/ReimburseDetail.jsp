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
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="ReimburseDetail.js"></script>
</head>
<body>
<%
	String aaz216 = request.getParameter("aaz216");
%>
<br>
<odin:base>
		<odin:hidden property="aaz216" value="<%=aaz216%>"/>
	<odin:tab id="tab" width="100%" height='530'>
   <odin:tabModel>
       <odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
       <odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>   
</odin:tab>

		<odin:editgrid property="grid2" autoFill="false" width="780" height="480" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />   
		  <odin:gridDataCol name="aka061" />
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" width="40" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号" hidden="true"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="100"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="150"/>
		  <odin:gridColumn  header="化学名" dataIndex="aka061" width="150"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		         {data:[]
			    }
		</odin:griddata>		
		</odin:editgrid>

		<odin:editgrid property="grid3"  width="780" height="480" applyTo="gridDiv_grid2">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" /> 
		  <odin:gridDataCol name="aka061" />  
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" width="40" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号" hidden="true" dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="100"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="150"/>
		  <odin:gridColumn  header="化学名" dataIndex="aka061" width="150"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		       {data:[]
			    }
		</odin:griddata>		
	</odin:editgrid>	
</odin:base>
<script type="text/javascript">
	var qemDTO ={};
	alert("111");
	qemDTO.aaz216 = document.all.aaz216.value;
	queryItem(qemDTO,itemQuerySuccess,null);
</script>
</body>
</html>

