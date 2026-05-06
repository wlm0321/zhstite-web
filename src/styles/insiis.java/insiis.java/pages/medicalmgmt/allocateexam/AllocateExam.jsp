<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body> 
<odin:base>
<odin:MDParam></odin:MDParam>
<script>
		  function doSave()
		  {
			  alert('按钮单击事件触发！');     
		  }
</script>
<script type="text/javascript" src="AllocateExam.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="生成结算数据(<U>C</U>)"  handler="onSave" iconCls="iconToolBarBtnCompute"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocateexam/SaveAction.do?method=save" method="post">
<table width="98%" align="center">
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr> 
		   	 <odin:textEdit property="aae001" label="年度" required="true" size="24"/>	  
			 <td colspan="2">
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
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

<odin:gridSelectColJs name="aka018" codeType="aka018"/>
<odin:editgrid property="grid1" autoFill="false" title="结算信息" width="780" height="400">
<odin:gridDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aka018" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="eke087" />
  <odin:gridDataCol name="eke090" />
  <odin:gridDataCol name="eke088" type="float"/>
  <odin:gridDataCol name="aaz107"/>
  <odin:gridDataCol name="aae001"/>
  <odin:gridDataCol name="eke089" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="年度" dataIndex="aae001" width="80"/>
  <odin:gridColumn  header="医疗机构编号" dataIndex="aaz107" width="100"/>
  <odin:gridColumn  header="医院名称" dataIndex="aae044" width="120"/>
  <odin:gridColumn  header="体检人次" dataIndex="eke087" width="80"/>
  <odin:gridColumn  header="体检费用/次" dataIndex="eke090" width="80"/>
  <odin:gridColumn  header="体检总费用" dataIndex="eke088" width="80"/>
  <odin:gridColumn  header="应付总额" dataIndex="eke089" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

