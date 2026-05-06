<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务查询</title>
<odin:head/>
<script type="text/javascript" src="QueryFinishInfo.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<style type="text/css">
.redbackgroundcolor {
	background-color: #C4FFFF;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>


<odin:groupBox title="待遇调整条件">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr> 
		<odin:select property="aab301" label="所属区" codeType="AAB301" filter=" aaa102 in('330402','330403','330411') " editor="false" onchange="getEab009"></odin:select>
		<odin:select property="eab009" label="镇/街道" codeType="EAB009" editor="false" filter=" aaa102 not in('102','104','106','107','203') " onchange="getEab030"></odin:select>
		<odin:select property="eab030" label="村/社区" codeType="EAB030" editor="false" ></odin:select>			
	</tr>
	<tr>
		<odin:select property="hkc142" label="申请类型" codeType="HKC142" filter=" aaa102 ='0' " editor="false"></odin:select>
		<odin:select property="hkc184" label="结果" data="['1','已完结'],['0','审批中']" editor="false" ></odin:select>
		<odin:select property="mzfcid" label="流程阶段" codeType="MZFCID" editor="false"></odin:select>
		<odin:hidden property="eae031"/>
	</tr>
	<tr>
		<odin:dateEdit property="aae217_a" label="开始时间" />
		<odin:dateEdit property="aae217_b" label="结束时间" />
	</tr>
	<tr>
		<td width="60" colspan="2">
 				<table>
 					<tr>
 						<td>
 							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
 						</td>
 						<td align="center" >
 							<odin:button text="设定查询条件" handler="openSetFilter"/>
 						</td>
 					</tr>
 				</table>
		 </td>
	</tr>
</table>	
</odin:groupBox>

<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="hkc142" codeType="HKC142" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc184" codeType="HKC184" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid" sm="cell" topToolBar="true" url="/com/insigma/siis/local/module/civilcheckmgmt/queryfinishinfo/QuerybusinessAction.do?method=querybusiness"  width="786" height="420" autoFill="false"  >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="hkc311"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc142"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc184"/>
	  <odin:gridDataCol name="hkc052"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae217" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="120" dataIndex="aaa" edited="false" align="center" renderer="changeToUrl"/>
  	  <odin:gridColumn  header="流程流水号" width="80" hidden="true" edited="false" dataIndex="hkc311" />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="functionid" width="80" hidden="true" edited="false" dataIndex="functionid" />
  	  <odin:gridColumn  header="opseno" width="80" hidden="true" edited="false" dataIndex="opseno" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="110" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="申请类型" width="70" edited="false" codeType="HKC142" editor="select" dataIndex="hkc142" />
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="结果" width="70" edited="false" dataIndex="hkc184" editor="select" codeType="hkc184" />
	  <odin:gridColumn  header="备注"  width="190" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="50" dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间" width="80" dataIndex="aae217"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<odin:gridSelectColJs name="lbrackrt" codeType="LBRACKET" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="rbracket" codeType="RBRACKET" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="operator" codeType="OPERATOR" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="logic" codeType="LOGIC" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="field" codeType="FIELD" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="ALA040" codeType="ALA040" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="ALC060" codeType="ALC060" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAC004" codeType="AAC004" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAA152" codeType="AAA152" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AAA154" codeType="AAA154" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="AIC161" codeType="AIC161" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAE028" codeType="EAE028" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAC049" codeType="EAC049" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="EAE035" codeType="EAE035" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE116" codeType="AAE116" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="EAE003" codeType="EAE003" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="AAE145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="EIC081" codeType="EIC081" ></odin:gridSelectColJs>
<odin:editgrid property="list1" title="查询条件" sm="row" width="780" height="300">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="lbrackrt" />
		<odin:gridDataCol name="field" />
		<odin:gridDataCol name="operator" />
	  	<odin:gridDataCol name="value"/>
	  	<odin:gridDataCol name="values"/>
	  	<odin:gridDataCol name="rbracket"/>
	  	<odin:gridDataCol name="logic" />
	  	<odin:gridDataCol name="aaa100" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>	
		<odin:gridColumn  header="左括号" dataIndex="lbrackrt" editor="select" edited="false" codeType="LBRACKET" width="80"/>
		<odin:gridColumn  header="条件" dataIndex="field" editor="select" edited="false" codeType="FIELD" width="300" editorId="field_filter"/>
		<odin:gridColumn  header="运算符" dataIndex="operator" editor="select" edited="false" codeType="OPERATOR" width="100"/>
		<odin:gridColumn  header="值(代码)" dataIndex="value" editor="text" edited="false" width="130" hidden="true"/>
		<odin:gridColumn  header="值" dataIndex="values" editor="text" edited="false" width="130"/>
		<odin:gridColumn  header="右括号" dataIndex="rbracket" editor="select" edited="false" codeType="RBRACKET" width="80" />
		<odin:gridColumn  header="逻辑符" dataIndex="logic" editor="select" edited="false" codeType="LOGIC" width="100"/>
		<odin:gridColumn  header="" dataIndex="aaa100" width="100" editor="text" hidden="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>

</odin:base>
<script>
	Ext.onReady(function(){
		query();
	});
</script>
</body>
</html>

