<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员信息查询</title>
<odin:head/>
<script type="text/javascript" src="AllAroundQuery.js"></script>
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
       <odin:tabItem title="操作日志" id="tab2"></odin:tabItem>
       <odin:tabItem title="家庭成员信息" id="tab3" />
       <odin:tabItem title="发放明细查询" id="tab4" isLast="true"></odin:tabItem>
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
		<odin:select property="hkc013" label="家庭户口" codeType="HKC013" onchange="filterChange" editor="false"></odin:select>
		<odin:select property="hkc010" label="家庭类别" codeType="HKC010" onchange="filterChange" editor="false"></odin:select>
		<odin:select property="hkc012" label="低保类型" codeType="HKC012" onchange="filterChange" editor="false"></odin:select>
	</tr>
	<tr>
		<odin:select property="jzlb" label="救助类别" data="['0','低保'],['1','边缘户'],['2','支出型贫困']" editor="false" onchange="filterChange"/>
		<odin:select property="hkc009" label="申请类型" codeType="HKC009" editor="false" onchange="filterChange"/>
		<odin:select property="hkc028" label="健康状况" codeType="HKC028" onchange="filterChange"/>
	</tr>
	<tr>
		<odin:select property="hkc015" label="困难类型" codeType="HKC015" onchange="filterChange" editor="false"/>
		<odin:select property="hkc187" label="是否集中供养" codeType="HKC187" editor="false" onchange="filterChange"></odin:select>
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
<odin:gridWithPagingTool property="grid" topToolBar="myToolBar"  width="786" height="300" autoFill="false" url="/common/pageQueryAction.do?method=query" pageSize="20" rowDbClick="doquery">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc188"/>
	  <odin:gridDataCol name="eab009"/>
	  <odin:gridDataCol name="eab030"/>
	  <odin:gridDataCol name="opseno"/>
	  <odin:gridDataCol name="functionid"/>
	  <odin:gridDataCol name="hkc009"/> 
	  <odin:gridDataCol name="hkc013"/>
	  <odin:gridDataCol name="hkc010"/>
	  <odin:gridDataCol name="hkc014"/>
	  <odin:gridDataCol name="hkc176"/>
	  <odin:gridDataCol name="hkc178"/>
	  <odin:gridDataCol name="hkc077"/>
	  <odin:gridDataCol name="hkc093"/>
	  <odin:gridDataCol name="hkc021"/>
	  <odin:gridDataCol name="aae008"/>
	  <odin:gridDataCol name="aae010" />
	  <odin:gridDataCol name="hkc200"/>
	  <odin:gridDataCol name="hkc700"/>
	  <odin:gridDataCol name="hkc701"/>
	  <odin:gridDataCol name="hkc702"/>
	  <odin:gridDataCol name="hkc301" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="50" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="50" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="低保证号" width="50" edited="false" dataIndex="hkc188" />
  	  <odin:gridColumn  header="镇街道" width="60" edited="false" dataIndex="eab009" editor="select" codeType="EAB009"/>
  	  <odin:gridColumn  header="村社区" width="60" edited="false" dataIndex="eab030" editor="select" codeType="EAB030"/>
  	  <odin:gridColumn  header="opseno" hidden="true" width="70" edited="false"  dataIndex="opseno" />
	  <odin:gridColumn  header="functionid" hidden="true" width="50"  dataIndex="functionid" edited="false"  />
	  <odin:gridColumn  header="申请类别"   width="60" codeType="HKC009"  dataIndex="hkc009" edited="false" editor="select"/>
	  <odin:gridColumn  header="家庭户口"  width="60" codeType="HKC013" dataIndex="hkc013" editor="select" edited="false"/>
	  <odin:gridColumn  header="家庭类别"   width="70" dataIndex="hkc010" edited="false" codeType="HKC010" editor="select" edited="false"/>
	  <odin:gridColumn  header="家庭总人口"   width="70" dataIndex="hkc014" edited="false"  edited="false"/>
	  <odin:gridColumn  header="享受待遇人数"   width="80" dataIndex="hkc176" edited="false"   edited="false"/>
	  <odin:gridColumn  header="初次享受低保时间"   width="90" dataIndex="hkc178" edited="false"  edited="false"/>
	  <odin:gridColumn  header="救助总金额"  width="70"  dataIndex="hkc077"  edited="false" />
	  <odin:gridColumn  header="家庭合计收入"  width="70"  dataIndex="hkc093"  edited="false" />
	  <odin:gridColumn  header="致贫原因"  width="500"  dataIndex="hkc021"  edited="false" />
	  <odin:gridColumn  header="发放银行"   width="80" dataIndex="aae008" editor="select" codeType="AAE008" edited="false"  edited="false"/>
	  <odin:gridColumn  header="银行账号"   width="150" dataIndex="aae010" edited="false"  edited="false" />
	  <odin:gridColumn  header="银行开户卡名称"   width="80" dataIndex="hkc200"  edited="false"  edited="false"/>
	  <odin:gridColumn  header="银行卡开户身份证"   width="150" dataIndex="hkc301" edited="false"  edited="false" />
	  <odin:gridColumn  header="水表号"   width="80" dataIndex="hkc700"  edited="false"  edited="false"/>
	  <odin:gridColumn  header="水表户主姓名"   width="80" dataIndex="hkc701"  edited="false"  edited="false"/>
	  <odin:gridColumn  header="水表户主身份证"   width="80" dataIndex="hkc702"  edited="false"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>	
</odin:gridWithPagingTool>
<odin:groupBox title="人员列表数据统计">
	<table>
		<tr>
			<odin:numberEdit property="hkc014" label="家庭总人口" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc176" label="享受待遇人数" readonly="true"></odin:numberEdit>
			<odin:numberEdit property="hkc077" label="救助总金额" readonly="true"></odin:numberEdit>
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
</div>
</odin:tabCont >
<odin:tabCont itemIndex="tab2" className="">
      <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
</odin:tabCont>
<odin:tabCont itemIndex="tab3" className="">
      <table>
      <tr><td><iframe frameborder='0' id="iframe" width='780' height='750'></iframe></td></tr>
      </table>
</odin:tabCont>
<odin:hidden property="oldaac001"/>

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
		'totalCount':0,
 		'data':[]	
	}
</odin:gridJsonData>		
</odin:editgrid>
<odin:tabCont itemIndex="tab4" className="">
      <table>
			<tr>
				<odin:dateEdit property="bgAae002" label="年月" format="Ym" />
				<td><div>—</div></td>
				<odin:dateEdit property="edAae002" label="-" format="Ym" />
				<td width="40"></td>
				<td><odin:button text="查询" handler="query2"/></td>
			</tr>
		</table>
		<odin:toolBar property="myToolBar4">
 			<odin:fill></odin:fill>		
 			<odin:separator />
 			<odin:buttonForToolBar text="导出" handler="expPersonInfo2" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
		<odin:window src="/pages/civilmgmt/allaroundquery/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin2" height="160"></odin:window>
		<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae008" codeType="AAE008" ></odin:gridSelectColJs>   
		<odin:gridWithPagingTool property="historyMonthPayInfo"
			topToolBar="myToolBar4" title="查询结果" url="/common/pageQueryAction.do?method=query" isFirstLoadData="false"
			autoFill="false"  width="768" height="350" counting="true" rowDbClick="doDbClick">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz047" />
				<odin:gridDataCol name="aae002" />
				<odin:gridDataCol name="eac046" />
				<odin:gridDataCol name="aae145" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae010" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="" dataIndex="eaz047" hidden="true" />
				<odin:gridColumn header="年月" dataIndex="aae002" width="60"
					align="center" />
				<odin:gridColumn header="支付总额" dataIndex="eac046" width="70"
					align="center" />
				<odin:gridColumn header="支付方式" dataIndex="aae145" codeType="AAE145"
					editor="select" edited="false" width="100" align="center" />
				<odin:gridColumn header="发放银行" dataIndex="aae008" codeType="AAE008"
					editor="select" edited="false" width="100" align="center" />
				<odin:gridColumn header="银行帐号" dataIndex="aae010" width="150"
					align="center" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:tabCont>

</odin:tab>

</odin:base>
</body>
</html>


