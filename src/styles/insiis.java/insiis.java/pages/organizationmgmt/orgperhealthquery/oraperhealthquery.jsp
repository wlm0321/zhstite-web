<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>单位人员医保查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="oraperhealthquery.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

</head>

<body>

<tags:SysParam/>
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件" width="778">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		   	    <odin:select property="ywlx"   data="['1', '单位新增'],['2', '单位变更'],['3', '人员新增'],['4', '人员减少'],['5', '人员在职转退休']" label="类型"  colspan="5"></odin:select>
				<odin:dateEdit property="aae002" label="业务期" size="25" format="Ym" />
				<odin:select property="aab301" label="所属行政区" codeType="AAB301"  ></odin:select>
	      		
			    <td ><odin:button text="查询(<U>Q</U>)" handler ="query"/></td>
		   </tr>
		</table>
		</odin:groupBox>
		
    </td>  
</tr>	
</table>

<odin:toolBar property="myToolBar">
				<odin:fill></odin:fill>
		 			<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
</odin:toolBar>

<odin:gridSelectColJs name="akc021" codeType="AKC021" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" autoFill="false" topToolBar="myToolBar"  url="/common/pageQueryAction.do?method=query" pageSize="100"  title="人员信息"     width="778"  height="500">
<odin:gridJsonDataModel>
	<odin:gridDataCol name = "aab001" />
	<odin:gridDataCol name = "aab004"/>
	<odin:gridDataCol name = "eac001"/>	
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name = "aae135"/>
	<odin:gridDataCol name = "aac003"/>
	<odin:gridDataCol name = "eae020"/>
	<odin:gridDataCol name = "akc021"/>	
	<odin:gridDataCol name = "aae030"/>
	<odin:gridDataCol name = "aae031"/>
	<odin:gridDataCol name = "ekb028"/>
	<odin:gridDataCol name = "eke132" isLast = "true"/>	
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	 <odin:gridColumn  header ="单位编码" dataIndex ="aab001"  width = "80" />
	 <odin:gridColumn  header = "单位名称"  dataIndex = "aab004" width = "150"  />
	 <odin:gridColumn  header = "人员编码" dataIndex = "eac001" width = "80"  edited="false"  renderer="changeToUrl"/>
	<odin:gridColumn header="人员ID" width="100" dataIndex="aac001"
				edited="false" hidden="true"/>
	 <odin:gridColumn  header = "身份证" dataIndex = "aae135" width = "120"  />
	 <odin:gridColumn  header = "姓名" dataIndex = "aac003" width = "80"  />
	 <odin:gridColumn  header = "医保险种类型" dataIndex = "eae020" codeType="EAE020" editor="select" edited="false" width = "80"  />
	 <odin:gridColumn  header = "医疗人员类别" dataIndex = "akc021" codeType="akc021" editor="select"  edited="false" width = "120"  />
	 <odin:gridColumn  header = "待遇开始" dataIndex = "aae030"  width = "80"  />
	 <odin:gridColumn  header = "待遇结束" dataIndex = "aae031"  width = "80"  />
	 <odin:gridColumn  header = "本年划入" dataIndex = "ekb028"   width = "80"  />
 	 <odin:gridColumn  header = "本年清退" dataIndex = "eke132" width = "80" isLast = "true" /> 
 </odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
	
<script>
	Ext.onReady(function(){
	var date =SysParam.sysdate	;
	odin.setSelectValue("ywlx","1");
	document.all.aae002.value =date.format('Ym')	
	});
</script>
</body>
</html>

