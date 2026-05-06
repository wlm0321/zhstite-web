<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>入院信息审核</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="fpAcquisitionVerify.js"></script>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<br>
<br>
<tags:BasicMedNewInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)"  handler="unAudit" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>


<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <odin:select property="aae044" hideTrigger="true" displayField="value" required="true" minChars="2" onchange="getInfo" 
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="18" label="定点医疗机构">		   
  		 	     </odin:select>	
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
			     <odin:textEdit property="akc190" label="住院号" size="18"/>
			     <odin:select property="eke066" codeType="eke066" label="比对结果" size="18"/>
			     <td  align="right"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			   </tr>
			   <odin:hidden property="aaz107" />
               <odin:hidden property="aac001" />	
               <odin:hidden property="akb020" />    
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/fpacquisitionverify/AuditAction.do?method=audit" method="post">
<odin:hidden property="flag" />
<odin:gridSelectColJs name="eke066" codeType="eke066"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke067" selectData="['1', '是'],['0', '否']"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke068" selectData="['1', '是'],['0', '否']"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke069" selectData="['1', '是'],['0', '否']"></odin:gridSelectColJs>
<odin:editgrid property="gridkc11" autoFill="false" title="指纹比对信息" width="768" height="200" rowDbClick="doDbClick">
<odin:gridDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="ekz022" />
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="akc190" />
  <odin:gridDataCol name="ake023" />
  <odin:gridDataCol name="akf002" />
  <odin:gridDataCol name="ekc004" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="ake020" />
  <odin:gridDataCol name="ekc006" /> 
  <odin:gridDataCol name="eke066" />
  <odin:gridDataCol name="eke067" />
  <odin:gridDataCol name="eke068" />
  <odin:gridDataCol name="eke069" /> 
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn header="选择"  width="50" dataIndex="check" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="就诊ID"   dataIndex="aaz217" hidden="true" />
  <odin:gridColumn  header="医院ID"   dataIndex="aaz107" hidden="true" />
  <odin:gridColumn  header="指纹核对ID"   dataIndex="ekz022" hidden="true" />
  <odin:gridColumn  header="审核状态" dataIndex="aae016" width="60"/>
  <odin:gridColumn  id="yes" header="社保编号"  dataIndex="aac001" width="60"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="60"/>
  <odin:gridColumn  header="住院号" dataIndex="akc190" width="60"/>
  <odin:gridColumn  header="科室ID"  dataIndex="ake023" hidden="true"/>
  <odin:gridColumn  header="科室"  dataIndex="akf002" width="60" />
  <odin:gridColumn  header="诊断疾病" dataIndex="ekc004" width="60"/>
  <odin:gridColumn  header="入院日期"  dataIndex="aae030" width="60"/>
  <odin:gridColumn  header="床位号"  dataIndex="ake020" width="50" />
  <odin:gridColumn  header="指纹编码"  dataIndex="ekc006" width="60"/>
  <odin:gridColumn  header="比对结果"   dataIndex="eke066" codeType="eke066" editor="select" edited="false" width="60"/>
  <odin:gridColumn  header="是否本人"   dataIndex="eke067" editor="select" edited="true" selectData="['1', '是'],['0', '否']" width="60"/>
  <odin:gridColumn  header="是否在院"   dataIndex="eke068" editor="select" edited="true" selectData="['1', '是'],['0', '否']" width="60"/>
  <odin:gridColumn  header="入院是否合法"   dataIndex="eke069" editor="select" edited="true" selectData="['1', '是'],['0', '否']" width="100"/>
  <odin:gridColumn  header="详细原因"  dataIndex="aae013" editor="text" edited="true" width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
        	 data:[]
        }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>

<odin:tab id="tab" width="98%" height="240">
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

	<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aka075" codeType="aka075"></odin:gridSelectColJs>
	<odin:editgrid property="grid2" autoFill="false" width="768" height="240" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />   
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="定点医疗机构ID" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗就诊ID" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="结算事件ID" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗费用明细ID" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗费用单据ID" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60" isLast="true"/>
	
		</odin:gridColumnModel>
		<odin:griddata>
		         {data:[]
			    }
		</odin:griddata>		
		</odin:editgrid>
		
		<odin:editgrid property="grid3"  width="768" height="240" applyTo="gridDiv_grid2">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />   
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		   <odin:gridColumn  header="人员ID" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="定点医疗机构ID" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗就诊ID" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="结算事件ID" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗费用明细ID" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="人员医疗费用单据ID" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="医嘱明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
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
</body>
</html>

