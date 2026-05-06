<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>待遇调整</title>
<odin:head/>
<script type="text/javascript" src="BatchAdjust.js"></script>
<script type="text/javascript" src="calcStub.js"></script>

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
	<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
	<odin:buttonForToolBar text="计算" handler="query" />
	<odin:buttonForToolBar text="保存" handler="save" isLast="true"/>
</odin:toolBar>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/batchadjust/SaveAction.do?method=save" method="post">
<odin:groupBox title="待遇调整条件">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:select property="eae060" label="调整类型" codeType="eae060" required="true" filter=" aaa102 ='2' " value="2" editor="false"></odin:select>
		<odin:select property="eae029" label="调整方式" required="true" codeType="eae029" filter=" aaa102='0' " value="0" />
		<odin:select property="eae003" label="救助类别" data="['80','低保'],['81','边缘户']" editor="false" required="true"></odin:select>
		<odin:hidden property="eae031"/>
	</tr>
	<tr>
		<odin:textIconEdit property="aaa036" label="待遇项目代码" required="true" iconClick="openBenefitQuery" onchange="aaa036Change()" />
		<odin:textEdit property="aaa037" label="待遇项目名称" />
		<odin:numberEdit property="eae030" label="调整标准" required="true"></odin:numberEdit>
	</tr>
	<tr>
		<odin:dateEdit property="aae041" label="开始年月" format="Ym" required="true"></odin:dateEdit>
		<odin:dateEdit property="aae042" label="结束年月" format="Ym" required="true"></odin:dateEdit>
	</tr>
	<tr>
		<odin:select property="aab301" label="所属区" codeType="AAB301" filter=" aaa102 in('330402','330403','330411') " editor="false" onchange="getEab009"></odin:select>
		<odin:select property="eab009" label="镇/街道" codeType="EAB009" editor="false" filter=" aaa102 not in('102','104','106','107','203') " onchange="getEab030"></odin:select>
		<odin:select property="eab030" label="村/社区" codeType="EAB030" editor="false" onchange="onchangeFilter"></odin:select>
	</tr>
	<div id="ssd"></div>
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

<odin:hidden property="filter"/>
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:gridSelectColJs name="hkc009" codeType="HKC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc013" codeType="HKC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc010" codeType="HKC010" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>    
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="eab009"/>
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="hkc009"/> 
	  <odin:gridDataCol name="aae041"/>
	  <odin:gridDataCol name="aae042"/>
	  <odin:gridDataCol name="eac062"/>
	  <odin:gridDataCol name="hkc014"/>
	  <odin:gridDataCol name="hkc176"/>
	  <odin:gridDataCol name="hkc077" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="50" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="镇街道" width="60" edited="false" dataIndex="eab009" editor="select" codeType="EAB009"/>
  	  <odin:gridColumn  header="村社区" width="60" edited="false" dataIndex="eab030" editor="select" codeType="EAB030"/>
	  <odin:gridColumn  header="申请类别"   width="60" codeType="HKC009"  dataIndex="hkc009" edited="false" editor="select"/>
	  <odin:gridColumn  header="开始年月"   width="80" dataIndex="aae041" edited="false"   edited="false"/>
	  <odin:gridColumn  header="终止年月"   width="80" dataIndex="aae042" edited="false"   edited="false"/>
	  <odin:gridColumn  header="补发月数"   width="60" dataIndex="eac062" edited="false"   edited="false"/>
	  <odin:gridColumn  header="家庭总人数"   width="80" dataIndex="hkc014" edited="false"   edited="false"/>
	  <odin:gridColumn  header="享受待遇人数"   width="80" dataIndex="hkc176" edited="false"   edited="false"/>
	  <odin:gridColumn  header="补发待遇金额"  width="70"  dataIndex="hkc077"  edited="false"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>
<odin:groupBox title="待遇调整统计">
	<table>
		<tr>
			<odin:numberEdit property="hkc014" label="调整人数" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc176" label="调整总金额" readonly="true"></odin:numberEdit>
			<odin:hidden property="hkc077"/>
		</tr>
	</table>
</odin:groupBox>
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
</odin:form>
</odin:base>
</body>
</html>


