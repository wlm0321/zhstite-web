<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>跨省就医未月结算数据查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="AllocateMonthlyCrossProQuery.js"></script>

<br>
<br>

<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
   		<td colspan="1">
				<table>
				<tr>
					<td nowrap>&nbsp;&nbsp;&nbsp;</td>
					<odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10" />
					<td nowrap>—</td>
					<odin:dateEdit property="ake010ed" onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
				</tr>			
				</table> 
			</td>		       
	  <odin:select property="aae044" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="20" label="定点机构">		   
  		 	 </odin:select>	
  		 	 <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	 
	 		<odin:hidden property="aaz107" />
	  	<tags:BasicPeopleInfoSimple/>
         <td colspan="3" align="left"><odin:button text="查询(<U>S</U>)" handler="onQuery" /></td>
   </tr>
       <tr>   
                        <td></td>             
							<td></td>	
							<td></td>	
							<td></td>             
							<td></td>	
							<td></td>			
                    </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac001"/>

<odin:toolBar property="myToolBar1">
<odin:fill></odin:fill>
<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo" isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>

<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>	
<odin:gridWithPagingTool property="grid1" autoFill="false" topToolBar="myToolBar1" 
		url="/common/pageQueryAction.do?method=query" pageSize="100" height="332" width="768" >
	<odin:gridJsonDataModel root="data" totalProperty="totalCount">
	  	<odin:gridDataCol name="aka077"/>
	  	<odin:gridDataCol name="eac001" />
	  	<odin:gridDataCol name="aac003" /> 
	  	<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="aae044" />
	    <odin:gridDataCol name="ake010" />
		<odin:gridDataCol name="aae030" /> 
		<odin:gridDataCol name="aae031" />
		<odin:gridDataCol name="akc264" type="float" /> 
		<odin:gridDataCol name="elc007" type="float" />
		<odin:gridDataCol name="ekb065" />
		<odin:gridDataCol name="ekb066" />
		<odin:gridDataCol name="akb067" /> 
		<odin:gridDataCol name="aaz216" /> 
	   	<odin:gridDataCol name="aae283" isLast="true"/>
   </odin:gridJsonDataModel>
   <odin:gridColumnModel>
   <odin:gridRowNumColumn />	
		<odin:gridColumn  header="退费标志" width="60" dataIndex="aka077" codeType="AKA077" editor="select" edited="false" />
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="60" />
		<odin:gridColumn  header="身份证号"  dataIndex="aae135" width="100" />
		<odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80" />
		<odin:gridColumn  header="就诊医院" width="100" dataIndex="aae044" />
		<odin:gridColumn  header="结算时间" width="80" dataIndex="ake010" />
		<odin:gridColumn  header="入院时间" width="80" dataIndex="aae030" />
		<odin:gridColumn  header="出院时间" width="80" dataIndex="aae031" />
		<odin:gridColumn  header="总费用" width="80" dataIndex="akc264"  edited="false" />
		<odin:gridColumn  header="合计报销金额" width="80" dataIndex="elc007" />   
		<odin:gridColumn  header="自费现金" width="80" dataIndex="ekb066"  />
		<odin:gridColumn  header="自负现金" width="80" dataIndex="ekb065" />
		<odin:gridColumn  header="现金支付" width="110" hidden="true" dataIndex="akb067" />
		<odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216"  />   
		<odin:gridColumn  header="结算次序号" width="80" dataIndex="aae283" isLast="true" />
		</odin:gridColumnModel>
	<odin:gridJsonData>
        {'totalCount':0,'data':[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<script type="text/javascript">
Ext.onReady(function(){ 
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		document.all.ake010bg.value=sysdate;
		document.all.ake010ed.value=sysdate;

});
</script>
</odin:base>   
</body>
</html>
<tags:SysParam />

