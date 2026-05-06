<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>低保医疗救助人员信息修改</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<style type="text/css">
table.gridtable {
	font-family: verdana,arial,sans-serif;
	font-size:12px;
	color:blue;
	border-width: 1px;
	border-color: #666666;
	border-collapse: collapse;
	margin-left:30px;
}
table.gridtable th {
	border-width: 1px;
	padding: 2px;
	font-weight:bold;
	text-align:center;
	border-style: solid;
	border-color: #666666;
}
table.gridtable td {
	border-width: 1px;
	padding: 2px;
	border-style: solid;
	border-color: #666666;
}
</style>
<script type="text/javascript" src="getBasicMessStub.js"></script>
<script type="text/javascript" src="civilthreenoorholdermodify.js"></script>
<script type="text/javascript" src="getPersonnelInfosStub.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<tags:BasicEmpInfo onPersonSelected="getPersonnelInfo" onPersonCleared=""/>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/civilmedical/civilthreenoorholdermodify/SaveAction.do?method=save" method="post">
<odin:hidden property="aae030n"/> 
<odin:hidden property="eac001"/> 
<odin:hidden property="aac001"/> 
<odin:hidden property="aac003"/> 
<odin:hidden property="aae135"/> 
<odin:hidden property="hkc326now"/> 
<odin:toolBar property="myToolBar1">
			<odin:fill></odin:fill>	
			<odin:buttonForToolBar text="删除" handler="doDel" iconCls="iconToolBarBtnRemove"/>
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="doAdd" iconCls="iconToolBarBtnAdd" isLast="true"/>
</odin:toolBar>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc326" codeType="HKC326" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc327" codeType="HKC327" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eka014" codeType="EKA014" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:editgrid property="hkm1" topBarId="myToolBar1"  title="人员信息列表" width="780" height="350" beforeedit="doReady" afteredit="doEdit" sm="row" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aaz308"/>
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aab301"/>
  <odin:gridDataCol name="eab009"/>
  <odin:gridDataCol name="eab030"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135"/>  
  <odin:gridDataCol name="aae140"/> 
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="hkc326"/> 
  <odin:gridDataCol name="hkc327"/>
  <odin:gridDataCol name="aae030"/> 
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="hkc329"/>
  <odin:gridDataCol name="eka014"/>
  <odin:gridDataCol name="hkc328"/>
  <odin:gridDataCol name="aae011"/>
  <odin:gridDataCol name="aae036"/>
  <odin:gridDataCol name="aae014"/>
  <odin:gridDataCol name="aae015"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="hkm1"  dataIndex="check" width="30" editor="checkbox" edited="false" checkBoxClick="checkBoxColClick" checkBoxSelectAllClick="checkBoxSelectAllClick"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="45"/>
  <odin:gridColumn  header="事件ID" dataIndex="aaz308" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="所属区"  dataIndex="aab301" width="60" editor="select" codeType="AAB301" edited="true" filter=" aaa102 in ('330402', '330403', '330411', '330404','330409')"/>
  <odin:gridColumn  header="镇街道"  dataIndex="eab009" width="60" editor="select" codeType="EAB009" edited="true" filter=" aaa105 in ('330402', '330403', '330411', '330404','330409')"/>
  <odin:gridColumn  header="村社区"  dataIndex="eab030" width="60" editor="select" codeType="EAB030" edited="true"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="135" edited="false" />
  <odin:gridColumn  header="大险种" dataIndex="aae140" width="50" editor="select" codeType="AAE140" edited="false" hidden="true"/> 
  <odin:gridColumn  header="小险种" dataIndex="eae020" width="50" editor="select" codeType="EAE020" edited="false" hidden="true"/> 
  <odin:gridColumn  header="救助大类" dataIndex="hkc326" width="80" editor="select" codeType="HKC326" required="true" edited="true"/> 
  <odin:gridColumn  header="救助小类" dataIndex="hkc327" width="100" editor="select" codeType="hkc327" filter="" required="true" edited="true"/>
  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="75" editor="date" format="Ymd" edited="true" required="true" hidden="false"/>
  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="75" editor="date" format="Ymd" edited="true" hidden="false" renderer="gridEdit"/>
  <odin:gridColumn  header="救助比例" dataIndex="hkc329" width="75" editor="number" decimalPrecision="2" maxLength="4" maxValue="1" minValue="0" required="true" edited="true"/>
  <odin:gridColumn  header="医保支付类型" dataIndex="eka014" width="70" editor="select" codeType="EKA014" edited="false" hidden="true"/> 
  <odin:gridColumn  header="优先级" dataIndex="hkc328" width="60" edited="false" hidden="true"/>
  <odin:gridColumn  header="经办人"  dataIndex="aae011" width="60" edited="false" hidden="true"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="75" editor="text" edited="false" hidden="true"/>
  <odin:gridColumn  header="审核人"  dataIndex="aae014" width="60" edited="false" hidden="true"/>
  <odin:gridColumn  header="审核时间" dataIndex="aae015" width="75" editor="text" edited="false" hidden="true"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>



<odin:hidden property="assistanceflag" value="0"/>

<table width="100%">
        <tr valign="top">
         <td>
			<odin:groupBox title="数据格式和代码查询">
				<table border="0" id="dl" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td>
				       <odin:panel title="数据格式和代码" property="panel0" contentEl="div0" collapsible="true" collapsed="true" frame="true" />
				     </td>
				   </tr>
				   			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>
<div id="div0">
	<label id="ppgs2" style="font-size:12px;color:blue;"><b>救助分类:</b><br></label>
	<table class="gridtable">
	  <tr>
	    <th colspan="2">救助大类</th><th colspan="2">救助小类</th>
	  </tr>
	  <tr>
	    <th>代码</th><th>名称</th><th>代码</th><th>名称</th>
	  </tr>
	  <tr>
	    <td rowspan="2" style="text-align:center;">1</td><td rowspan="2">一类救助对象</td>
	    <td style="text-align:center;">101</td><td>持《最低生活保障证》人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">102</td><td>持《农村五保和城镇"三无"供养证》人员</td>
	  </tr>
	  <tr>
	    <td rowspan="4" style="text-align:center;">2</td><td rowspan="4">二类救助对象</td>
	    <td style="text-align:center;">203</td><td>农村三老人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">204</td><td>持《特困残疾人优惠证》人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">205</td><td>持《特困职工优惠证》人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">206</td><td>持《城乡低收入困难家庭援助证》人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">3</td><td>三类救助对象</td>
	    <td style="text-align:center;">307</td><td>三类救助人员</td>
	  </tr>
	  <tr>
	    <td style="text-align:center;">4</td><td>残疾人救助</td>
	    <td style="text-align:center;">401</td><td>残疾人</td>
	  </tr>
	</table><br>
	<label id="ppgs4" style="font-size:12px;color:blue;"><b>救助比例格式:</b><br></label>
	<label id="ppgs41" style="font-size:12px;color:blue;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;以两位小数格式输入,例如:</label>
	<label id="ppgs42" style="font-size:12px;color:red;">&nbsp;&nbsp;0.58<br></label>
</div>
</odin:form>

<script>
	Ext.onReady(function(){
		var dataN=SysParam.opym;
		document.all.aae030n.value=dataN;
		aaaaa=1;
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

