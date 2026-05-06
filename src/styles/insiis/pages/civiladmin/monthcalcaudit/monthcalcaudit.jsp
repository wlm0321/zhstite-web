<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="monthcalcaudit.js"></script>
<script type="text/javascript" src="getauditinfoStub.js"></script>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar text="审核(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/civiladmin/monthcalcaudit/SaveAction.do?method=save" method="post">
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		       
     <odin:dateEdit property="aae030" label="月结算开始日期" size="20"  required="true" format="Ymd"/>
     <odin:dateEdit property="aae031" label="月结算结束日期" size="20"  required="true" format="Ymd"/>
	 <odin:select property="aka030" label="结算类型"  codeType="AKA030" filter="aaa102 in ('1','2')" onchange="gethosptial"/>  
   </tr>
   <tr>	
     <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
  	 </odin:select>	
  	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
  	 <odin:hidden property="aaz107" />
	 <odin:hidden property="akb020" />
	 <td ><odin:button text="查询(<U>Q</U>)" handler ="query"/></td>
   </tr>
</table>
</odin:groupBox> 
<odin:hidden property="grid1Data"/>
<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:gridSelectColJs name="aka030" codeType="aka030"/>
<odin:grid property="grid1" autoFill="false" title="定点医疗机构费用拨付信息" width="778" height="380">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aaz272" />
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="aka030" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aaz107" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae209" />
  <odin:gridDataCol name="ake056" />
  <odin:gridDataCol name="ekb016" type="float"/>
  <odin:gridDataCol name="ekb007" type="float"/>
  <odin:gridDataCol name="ekb008" type="float"/>
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aae036"  isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="民政医疗月结算ID" dataIndex="aaz272" hidden="true"  width="60"/>
  <odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="结算类型" dataIndex="aka030" codeType="aka030" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="医疗机构编码" dataIndex="akb020" width="80"/>
  <odin:gridColumn  header="医疗机构名称" dataIndex="aae044" width="80"/>
  <odin:gridColumn  header="医疗机构ID" dataIndex="aaz107" hidden="true"/>
  <odin:gridColumn  header="结算开始日期" dataIndex="aae030" width="70"/>
  <odin:gridColumn  header="结算终止日期" dataIndex="aae031" width="70"/>
  <odin:gridColumn  header="结算年月" dataIndex="aae209" width="70"/>
  <odin:gridColumn  header="结算日期" dataIndex="ake056" width="70"/>
  <odin:gridColumn  header="民政补助支出合计" dataIndex="ekb016" width="70"/>
  <odin:gridColumn  header="民政救助支出合计" dataIndex="ekb007" width="70"/>
  <odin:gridColumn  header="民政优抚支出合计" dataIndex="ekb008" width="70"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="70" editor="text"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" editor="text" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
</odin:form>
</odin:base>
</body>
</html>

