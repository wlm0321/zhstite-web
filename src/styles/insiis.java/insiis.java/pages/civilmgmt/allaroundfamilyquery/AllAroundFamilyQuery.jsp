<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员信息查询</title>
<odin:head/>
<script type="text/javascript" src="AllAroundFamilyQuery.js"></script>
<script type="text/javascript" src="takePersonStub.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
<script type="text/javascript" src="checkFamilyInfoStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="操作日志" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
<odin:tabCont itemIndex="tab1" className="tab1">
<div id="one">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询" handler="query" isLast="true"/>
</odin:toolBar>
<tags:CivilInfo  onPersonSelected="selectquery" onPersonCleared=""/>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<odin:groupBox title="查询条件">
<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:hidden property="eae031"/>
		<odin:select property="aab301" label="所属区" filter=" aaa102 in('330402','330403','330411') "  codeType="AAB301" onchange="getEab009"></odin:select>
		<odin:select property="eab009" label="镇/街道" codeType="EAB009" filter=" aaa102 not in('102','104','106','107','203') " onchange="getEab030"/>
		<odin:select property="eab030" label="村/社区" codeType="EAB030" onchange="filterChange"/>
	</tr>
	<tr>
	 	<odin:select property="hkc023" label="与申请家庭关系"  editor="false" codeType="HKC023" onchange="filterChange"></odin:select>
        <odin:select property="hkc072" label="与户主关系"  editor="false" codeType="AAE144" onchange="filterChange"></odin:select>
        <odin:select property="hkc073" label="户口性质" editor="false" codeType="HKC073"  onchange="filterChange"></odin:select>
	</tr>
    <tr>
       <odin:select property="hkc029" label="特殊类别" editor="false" codeType="HKC029" onchange="filterChange"></odin:select>
       <odin:select property="hkc025" label="职业状态" editor="false" codeType="HKC025" onchange="filterChange"></odin:select>
	   <odin:select property="hkc027" label="婚姻状态" editor="false" codeType="AAC017" onchange="filterChange"></odin:select>
    </tr>
    <tr>
       
       <odin:select property="hkc028" label="健康状态" editor="false" codeType="HKC028" onchange="filterChange"></odin:select>
       <odin:select property="hkc168" codeType="HKC168" label="残疾等级" editor="false"  onchange="filterChange"></odin:select>
       <odin:select property="jzlb" label="救助类别" data="['0','低保'],['1','边缘户'],['2','支出型贫困']" editor="false" onchange="filterChange"/>
    </tr>
    <tr>
       <odin:select property="aac011" label="文化程度" editor="false" codeType="AAC011" onchange="filterChange"></odin:select>
       <odin:select property="hkc030" label="政治面貌" editor="false" codeType="HKC030" onchange="filterChange"></odin:select>
       <odin:select property="hkc034" label="是否享受医保" editor="false" codeType="HKC034" onchange="filterChange"></odin:select>
    </tr>
	<tr>
		<odin:select property="hkc033" label="医保类型" editor="false" codeType="HKC033" onchange="filterChange"></odin:select>
		<odin:select property="cfry" label="家庭成员信息重复" editor="false" data="['0','否'],['1','是']" onchange="filterChange"/> 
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
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc009" codeType="HKC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc023" codeType="HKC023" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc072" codeType="AAE144" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc073" codeType="HKC073" ></odin:gridSelectColJs>    
<odin:gridSelectColJs name="hkc029" codeType="HKC029" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc025" codeType="HKC025" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc027" codeType="AAC017" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc028" codeType="HKC028" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc168" codeType="HKC168" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="aac011" codeType="AAC011" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc030" codeType="HKC030" ></odin:gridSelectColJs>   
<odin:gridSelectColJs name="hkc034" codeType="HKC034" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc033" codeType="HKC033" ></odin:gridSelectColJs>    
<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" rowDbClick="doquery">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="aac001h"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="hkc070"/>
	  <odin:gridDataCol name="hkc071"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="aab301"/>
	  <odin:gridDataCol name="eab009"/>
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="hkc009"/>
	  <odin:gridDataCol name="hkc023"/> 
	  <odin:gridDataCol name="hkc072"/>
	  <odin:gridDataCol name="hkc073"/>
	  <odin:gridDataCol name="hkc029"/>
	  <odin:gridDataCol name="hkc025"/>
	  <odin:gridDataCol name="hkc027"/>
	  <odin:gridDataCol name="hkc028" />
	  <odin:gridDataCol name="hkc168"/>
	  <odin:gridDataCol name="hkc167"/>
	  <odin:gridDataCol name="aac011"/>
	  <odin:gridDataCol name="hkc030"/>
	  <odin:gridDataCol name="hkc034"/>
	  <odin:gridDataCol name="hkc033"/>
	  <odin:gridDataCol name="eac149" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001h" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="户主姓名" width="50" edited="false" dataIndex="hkc070" />
  	  <odin:gridColumn  header="户主身份证" width="50" edited="false" dataIndex="hkc071" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="50" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="所属区" width="60" edited="false" dataIndex="aab301" editor="select" codeType="AAB301"/>
  	  <odin:gridColumn  header="镇街道" width="60" edited="false" dataIndex="eab009" editor="select" codeType="EAB009"/>
  	  <odin:gridColumn  header="村社区" width="60" edited="false" dataIndex="eab030" editor="select" codeType="EAB030"/>
  	  <odin:gridColumn  header="opseno" hidden="true" width="70" edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true" width="50"  dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="申请类别" width="60" edited="false" dataIndex="hkc009" editor="select" codeType="HKC009"/>
	  <odin:gridColumn  header="与申请家庭关系"   width="60" codeType="HKC023"  dataIndex="hkc023" edited="false" editor="select"/>
	  <odin:gridColumn  header="与户主关系"  width="60" codeType="hkc072" dataIndex="hkc072" editor="select" edited="false"/>
	  <odin:gridColumn  header="户口性质"   width="70" dataIndex="hkc073" edited="false" codeType="HKC073" editor="select" edited="false"/>
	  <odin:gridColumn  header="特殊类别"   width="70" dataIndex="hkc029" editor="select" codeType="HKC029" edited="false"  edited="false"/>
	  <odin:gridColumn  header="职业状态"   width="80" dataIndex="hkc025" editor="select" codeType="HKC025" edited="false"   edited="false"/>
	  <odin:gridColumn  header="婚姻状态"   width="90" dataIndex="hkc027" editor="select" codeType="hkc027" edited="false"  edited="false"/>
	  <odin:gridColumn  header="健康状态"  width="70"  dataIndex="hkc028" editor="select" codeType="HKC028"  edited="false" />
	  <odin:gridColumn  header="残疾等级"   width="90" dataIndex="hkc168" editor="select" codeType="HKC168" edited="false"  edited="false"/>
	  <odin:gridColumn  header="残疾证号"   width="90" dataIndex="hkc167" edited="false"  edited="false"/>
	  <odin:gridColumn  header="文化程度"  width="70"  dataIndex="aac011" editor="select" codeType="AAC011"  edited="false" />
	  <odin:gridColumn  header="政治面貌"  width="70"  dataIndex="hkc030" editor="select" codeType="HKC030"  edited="false" />
	  <odin:gridColumn  header="是否享受医保"  width="70"  dataIndex="hkc034" editor="select" codeType="HKC034"  edited="false" />
	  <odin:gridColumn  header="医保类型"  width="70"  dataIndex="hkc033" editor="select" codeType="HKC033"  edited="false" />
	  <odin:gridColumn  header="医保卡号"   width="150" dataIndex="eac149" edited="false"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>
<div style="display:none;">
<odin:groupBox title="人员列表数据统计" >
	<table>
		<tr>
			<odin:numberEdit property="hkc014" label="家庭总人口" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc176" label="享受待遇人数" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc077" label="救助总金额" readonly="true"></odin:numberEdit>
		</tr>
	</table>
</odin:groupBox>
</div>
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
</div>
</odin:tabCont>
<odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
</odin:tabCont>
<odin:editgrid property="grid2" applyTo="gridDiv_grid2" width="786" height="556" autoFill="true" sm="row"  rowDbClick="getChangeInfo" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="title"/> 
	  <odin:gridDataCol name="aae011"/>
	  <odin:gridDataCol name="aae217"/>
	  <odin:gridDataCol name="aae012" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="150" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="opseno" hidden="true"  edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true"   dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="业务名称"   width="140"  dataIndex="title" edited="false"/>
	  <odin:gridColumn  header="aae011" hidden="true"  dataIndex="aae011" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办人"   width="70" dataIndex="aae012" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间"  width="130"  dataIndex="aae217"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:tab>

</odin:base>
</body>
</html>


