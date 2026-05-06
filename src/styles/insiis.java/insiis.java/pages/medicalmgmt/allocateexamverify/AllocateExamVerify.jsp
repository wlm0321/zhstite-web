<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script> 
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocateexamverify/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="AllocateExamVerify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核通过(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>	
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)" handler="unSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<table width="98%" align="center">
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr> 
		   	 <odin:textEdit property="aae001" label="年度"  size="24"/>	  
			 <td colspan="2">
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" label="结算日期"  onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
		           </tr>			
		        </table>
			 </td>
		     <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" 
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="24" label="定点医疗机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td> 
			 
			 <td align="left"><odin:button text="查询" handler ="onQuery" /></td>
		   </tr>      				 
		</table>
		<odin:hidden property="aaz107" />
	</odin:groupBox>  
   </td>
</tr>	
</table>

<odin:gridSelectColJs name="aae016" codeType="AAE016"/>
<odin:grid property="grid1" autoFill="false" title="结算信息" rowDbClick="doDbClick" width="780" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="eke087" />
  <odin:gridDataCol name="eke090" />
  <odin:gridDataCol name="eke088" type="float"/>
  <odin:gridDataCol name="aaz107"/>
  <odin:gridDataCol name="aae001"/>
  <odin:gridDataCol name="ekz036"/>
  <odin:gridDataCol name="eke089" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="审核状态" dataIndex="aae016" codeType="AAE016" editor="select" edited="false"  width="60"/>
  <odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="100"/>
  <odin:gridColumn  header="医院名称" dataIndex="aae044" width="120"/>
  <odin:gridColumn  header="体检人次" dataIndex="eke087" width="80"/>
  <odin:gridColumn  header="体检费用/次" dataIndex="eke090" width="80"/>
  <odin:gridColumn  header="体检总费用" dataIndex="eke088" width="80"/>
  <odin:gridColumn hidden="true" header="医疗机构ID" dataIndex="aaz107" width="80"/>
  <odin:gridColumn hidden="true" header="年度" dataIndex="aae001" width="80"/>
  <odin:gridColumn hidden="true" header="结算ID" dataIndex="ekz036" width="80"/>
  <odin:gridColumn  header="应付总额" dataIndex="eke089" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>

			<odin:groupBox title="费用明细信息">
			<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="akb020" readonly="true" label="医疗机构编号"/> 
			     <odin:textEdit property="aae0441" readonly="true" label="医院名称" />
			   </tr>
			   <tr>
			     <odin:textEdit property="eke087" readonly="true" label="体检人次" /> 
			     <odin:textEdit property="eke090" readonly="true" label="体检费用/次" />
			     <odin:textEdit property="eke088" readonly="true" label="体检总费用" />
			   </tr>
			   <tr>
			     <odin:textEdit property="eke088_t" label="调整金额" />
			     <odin:hidden property="ekz036"/>	
			     <odin:hidden property="flag"/>	
			   </tr>		   
			 </table> 
		</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

