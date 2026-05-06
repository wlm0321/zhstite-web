<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>非常规拨付数据生成</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="reimburseEspecially.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<body>
<odin:base>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="拨付数据生成(<U>C</U>)" handler ="doSave" iconCls="iconToolBarBtnCompute"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>

<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>		       
	    <odin:dateEdit property="aae030" label="非常规拨付开始日期" size="20" onkeydown="doTab(this)" onblur="doTime(this)" required="true"/>
	    <td width="150"></td>
	    <odin:dateEdit property="aae031" label="非常规拨付结束日期" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" required="true"/>		   
	   </tr>
	   <tr>
	     <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
   		 </odin:select>	
   		 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
   		 <odin:hidden property="aaz107"/><odin:hidden property="akb020"/> 
	     <td width="200"></td>
	     <td></td>
	     <td width="40"></td>
		 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	   </tr>
	</table>
</odin:groupBox> 

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseespecially/SaveAction.do?method=save" method="post">
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:editgrid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" counting="true" grouping="true" groupCol="费用合计" width="778" height="400">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="eaz016" />
  <odin:gridDataCol name="eaz020" type="float"/>
  <odin:gridDataCol name="eaz021" type="float"/>
  <odin:gridDataCol name="eaz022" type="float"/>
  <odin:gridDataCol name="eaz023" type="float"/>
  <odin:gridDataCol name="akb094" type="float" />
  <odin:gridDataCol name="费用合计" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="开始日期" hidden="true" dataIndex="aae030" />
  <odin:gridColumn  header="结算日期" hidden="true" dataIndex="aae031" />
  <odin:gridColumn  header="结算状态"dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="60"/>
  <odin:gridColumn  header="机构名称" dataIndex="aae044" width="100"/>
  <odin:gridColumn  header="定点医疗机构ID" hidden="true" dataIndex="aaz107" width="100"/>
  <odin:gridColumn  header="非常规人次" countType="sum" dataIndex="eaz016" width="80"/>
  <odin:gridColumn  header="非常规统筹费用" countType="sum" dataIndex="eaz020" width="80"/>
  <odin:gridColumn  header="非常规已结费用" countType="sum" dataIndex="eaz021" width="80"/>
  <odin:gridColumn  header="超定额费用" countType="sum" dataIndex="eaz022" width="80"/>
  <odin:gridColumn  header="专家扣款" countType="sum" dataIndex="eaz023" width="80"/>
  <odin:gridColumn  header="非常规应付费用" countType="sum" dataIndex="akb094" width="80" />
  <odin:gridColumn hidden="true" dataIndex="费用合计" isLast="true"/>
 </odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>


</td></tr>
</table>
</odin:base>
</body>
</html>

