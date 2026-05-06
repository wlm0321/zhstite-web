<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇算法匹配维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="treatAlgorithmMatch.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="queryInfoStub.js"></script>
</head>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="新增(<U>N</U>)"  handler="doNew" iconCls="iconToolBarBtnAdd"/>	
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text=""/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>

<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:grid property="grid1" title="待遇算法"  rowDbClick="doDbClick_g1" autoFill="true" width="780" height="200" >
	<odin:gridJsonDataModel >
	  <odin:gridDataCol name="eke029" />
	  <odin:gridDataCol name="eke030" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aae100" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="算法ID" dataIndex="eke029" width="60"/>
	  <odin:gridColumn  header="算法名称" dataIndex="eke030" editor="text" width="150"/>
	  <odin:gridColumn  header="开始日期" dataIndex="aae030"  width="80"/>
	  <odin:gridColumn  header="终止日期" dataIndex="aae031"  width="80"/>
	  <odin:gridColumn  header="有效标志" dataIndex="aae100" width="80" codeType="AAE100" editor="select" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
	        	data:[]
	    	}
	</odin:gridJsonData>		
</odin:grid> 

<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="aae100"></odin:gridSelectColJs>
<odin:editgrid property="grid2" title="待遇算法匹配" autoFill="false" width="780" rowDbClick="doDbClick_g2" height="200" >
	  <odin:gridJsonDataModel >
	  <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="eke028" />
	  <odin:gridDataCol name="eke029" />
	  <odin:gridDataCol name="eke030" />
	  <odin:gridDataCol name="eae020" />
	  <odin:gridDataCol name="akc021" />
	  <odin:gridDataCol name="aka130" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="aae013" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  dataIndex="check" gridName="grid2" header="selectall" editor="checkbox" edited="true" width="30"/>
	  <odin:gridColumn hidden="true" header="待遇配置算法ID" dataIndex="eke028" width="60"/>
	  <odin:gridColumn hidden="true" header="算法ID" dataIndex="eke029" width="60"/>
	  <odin:gridColumn  header="算法名称" dataIndex="eke030" width="150"/>
	  <odin:gridColumn  header="大险种类型" dataIndex="eae020" codeType="eae020" edited="false" editor="select" width="80"/>
	  <odin:gridColumn  header="医疗人员类别" dataIndex="akc021" codeType="akc021" edited="false" editor="select" width="80"/>
	  <odin:gridColumn  header="结算类别" dataIndex="aka130" codeType="aka130" edited="false" editor="select" width="60"/>
	  <odin:gridColumn  header="开始日期" dataIndex="aae030"  width="80"/>
	  <odin:gridColumn  header="终止日期" dataIndex="aae031"  width="80"/>
	  <odin:gridColumn  header="当前有效标志" dataIndex="aae100" codeType="aae100" edited="false" editor="select"  width="150"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013"  width="80" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
	        	data:[]
	    	}
	</odin:gridJsonData>		
</odin:editgrid>  
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/treatalgorithmmatch/SaveAction.do?method=save" method="post">
<odin:groupBox title="基金分段明细">
	<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="eke030" label="算法名称"  size="12"/>
	     <odin:select property="eae020" label="大险种类型" codeType="eae020" size="12"/>		
	     <odin:select property="akc021" label="医疗人员类别" codeType="akc021"  size="12"/>
	     <odin:select property="aka130" label="结算类别" codeType="aka130" size="12"/>		 
	   </tr>
	   <tr>		
	     <odin:dateEdit property="aae030" label="开始日期" onkeydown="doTab(this)" onblur="doTime(this)" size="12"/>	
	     <odin:dateEdit property="aae031" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="12"/>	
	     <odin:select property="aae100" label="当前有效标志" codeType="aae100" size="12"/>
	     <odin:textEdit property="aae013" label="备注" size="12"/>								 
	   </tr>
	     <odin:hidden property="flag" value="1"/>
	   	 <odin:hidden property="eke028"/>
	   	 <odin:hidden property="eke029"/>	   
	</table>
</odin:groupBox>  
</odin:form>    		 
</html>

