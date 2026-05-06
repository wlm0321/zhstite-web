<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>村社区接口数据查询</title>
<odin:head/>
<script type="text/javascript" src="InfoQuery.js"></script>
<script type="text/javascript" src="queryInfoStub.js"></script>

<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
	<odin:fill/>
	<odin:buttonForToolBar  text="重新获取接口数据" handler="query"  isLast="true"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="hkc142"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<!-- 
<div id="div_old">
<odin:groupBox title="基本信息">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:textEdit property="aac003" label="姓名" readonly="true"/>
		<odin:textEdit property="aae135" label="身份证" readonly="true"/>
	</tr>
	</table>
</odin:groupBox>
<odin:groupBox title="社保信息">
	<table>
	<odin:tabLayOut></odin:tabLayOut>
	<tr>
		<odin:numberEdit property="hkc201_sb" label="养老金金额"  readonly="true"></odin:numberEdit>
		<odin:numberEdit property="hkc202_sb" label="失业金金额"  readonly="true"></odin:numberEdit>
		
	</tr>
	<tr>
		<odin:numberEdit property="hkc203_sb" label="养老缴费金额"  readonly="true"></odin:numberEdit>
		<odin:numberEdit property="hkc204_sb" label="失业缴费金额"  readonly="true"></odin:numberEdit>
		<odin:numberEdit property="hkc205_sb" label="医疗缴费金额"  readonly="true"></odin:numberEdit>
	</tr>
	tr></tr>
	</table>
	
</odin:groupBox>
</div>
-->

<div id="div_jtcy" >
	<odin:panel title="家庭成员" property="panel0" contentEl="div0" collapsible="true" collapsed="false" frame="true"/>
	<div id="div0"> 
		<odin:gridSelectColJs name="hkc023" codeType="HKC023"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc025" codeType="HKC025"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc026" codeType="HKC026"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc028" codeType="HKC028"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc029" codeType="HKC029"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc030" codeType="HKC030"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc032" codeType="HKC032"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc033" codeType="HKC033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc034" codeType="HKC034"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc168" codeType="HKC168"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac011" codeType="AAC011"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc072" codeType="AAE144"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc027" codeType="AAC017"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc073" codeType="HKC073"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid0" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc001"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="hkc023"/>
				<odin:gridDataCol name="hkc072"/>
				<odin:gridDataCol name="hkc024"/>
				<odin:gridDataCol name="hkc025"/>
				<odin:gridDataCol name="hkc026"/>
				<odin:gridDataCol name="hkc027"/>
				<odin:gridDataCol name="hkc028"/>
				<odin:gridDataCol name="hkc029"/>
				<odin:gridDataCol name="hkc030"/>
				<odin:gridDataCol name="hkc031"/>
				<odin:gridDataCol name="aae044"/>
				<odin:gridDataCol name="hkc032"/>
				<odin:gridDataCol name="hkc033"/>
				<odin:gridDataCol name="eac149"/>
				<odin:gridDataCol name="hkc034"/>
				<odin:gridDataCol name="hkc073"/>
				<odin:gridDataCol name="hkc167"/>
				<odin:gridDataCol name="hkc168"/>
				<odin:gridDataCol name="aac011"/>
				<odin:gridDataCol name="hkc035"/>
				<odin:gridDataCol name="hkc036"/>
				<odin:gridDataCol name="hkc037"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="姓名"       dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份号码"       dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="申请业务号"     dataIndex="hkc001" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员内码"       dataIndex="aac001" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="与申请家庭关系" dataIndex="hkc023" hidden="false" edited="false" width="80" codeType="HKC023" editor="select"/>
				<odin:gridColumn header="与户主关系"     dataIndex="hkc072" hidden="false" edited="false" width="80" codeType="AAE144" editor="select"/>
				<odin:gridColumn header="年龄"           dataIndex="hkc024" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="职业状态"       dataIndex="hkc025" hidden="false" edited="false" width="80" codeType="HKC025" editor="select"/>
				<odin:gridColumn header="人员类别"       dataIndex="hkc026" hidden="false" edited="false" width="80" codeType="HKC026" editor="select"/>
				<odin:gridColumn header="婚姻状况"       dataIndex="hkc027" hidden="false" edited="false" width="80" codeType="AAC017" editor="select"/>
				<odin:gridColumn header="健康状况"       dataIndex="hkc028" hidden="false" edited="false" width="80" codeType="HKC028" editor="select"/>
				<odin:gridColumn header="特殊类别"       dataIndex="hkc029" hidden="false" edited="false" width="80" codeType="HKC029" editor="select"/>
				<odin:gridColumn header="政治面貌"       dataIndex="hkc030" hidden="false" edited="false" width="80" codeType="HKC030" editor="select"/>
				<odin:gridColumn header="月收入"         dataIndex="hkc031" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="工作单位"       dataIndex="aae044" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="特定救助对象"   dataIndex="hkc032" hidden="false" edited="false" width="80" codeType="HKC032" editor="select"/>
				<odin:gridColumn header="医保类型"       dataIndex="hkc033" hidden="false" edited="false" width="80" codeType="HKC033" editor="select"/>
				<odin:gridColumn header="医保卡号"       dataIndex="eac149" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="是否享受医保"   dataIndex="hkc034" hidden="false" edited="false" width="80" codeType="HKC034" editor="select"/>
				<odin:gridColumn header="户口性质"       dataIndex="hkc073" hidden="false" edited="false" width="80" codeType="HKC073" editor="select"/>
				<odin:gridColumn header="残疾证号"       dataIndex="hkc167" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="残疾类型和等级" dataIndex="hkc168" hidden="false" edited="false" width="80" codeType="HKC168" editor="select"/>
				<odin:gridColumn header="文化程度"       dataIndex="aac011" hidden="false" edited="false" width="80" codeType="AAC011" editor="select"/>
				<odin:gridColumn header="提交时间"       dataIndex="hkc035" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="提交人"         dataIndex="hkc036" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="提交机构"       dataIndex="hkc037" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_sb" >
	<odin:panel title="社保信息" property="panel1" contentEl="div1" collapsible="true" collapsed="false" frame="true"/>
	<div id="div1"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid1" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="养老金金额"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="失业金金额"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="养老缴费金额"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="失业缴费金额"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="医疗缴费金额"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容6"          dataIndex="hkc206" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容7"          dataIndex="hkc207" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_cg" >
	<odin:panel title="车辆信息" property="panel2" contentEl="div2" collapsible="true" collapsed="false" frame="true"/>
	<div id="div2"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid2" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="机动车所有人"     dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="身份证明号码"     dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="号牌号码"        dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="中文品牌"        dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="车辆识别代码"     dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="发动机号"        dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="处理时间"        dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="制造厂名称"      dataIndex="hkc231" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="住所详细地址"    dataIndex="hkc240" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_fg" >
	<odin:panel title="房产信息" property="panel3" contentEl="div3" collapsible="true" collapsed="false" frame="true"/>
	<div id="div3"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid3" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="内容1"          dataIndex="hkc201" hidden="true" edited="false" width="80"/>  
				<odin:gridColumn header="内容2"          dataIndex="hkc202" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容3"          dataIndex="hkc203" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容4"          dataIndex="hkc204" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容5"          dataIndex="hkc205" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容6"          dataIndex="hkc206" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容7"          dataIndex="hkc207" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_gj" >
	<odin:panel title="公积金信息" property="panel4" contentEl="div4" collapsible="true" collapsed="false" frame="true"/>
	<div id="div4"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid4" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="公积金账号"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="工资基数"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="缴交额"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="缴交状态"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="单位公积金帐号"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="单位名称"          dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="个人余额"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="交换时间"          dataIndex="hkc208" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_gs" >
	<odin:panel title="工商信息" property="panel5" contentEl="div5" collapsible="true" collapsed="false" frame="true"/>
	<div id="div5"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid5" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="企业注册号"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="企业名称"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法定代表人（负责人）"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="行业类型"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="注册资本"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="成立日期"          dataIndex="hkc206" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="登记机关"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法人证件类型"          dataIndex="hkc208" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法人证件号码"          dataIndex="hkc209" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="交换时间"         dataIndex="hkc210" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="企业地址"         dataIndex="hkc231" hidden="false" edited="false" width="300"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="经营范围"         dataIndex="hkc240" hidden="false" edited="false" width="1400"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<div id="div_yh" >
	<odin:panel title="银行信息" property="panel6" contentEl="div6" collapsible="true" collapsed="false" frame="true"/>
	<div id="div6"> 
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="grid6" sm="cell" topToolBar="true" url="/common/pageQueryAction.do?method=query"  width="772" height="235" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="内容1"          dataIndex="hkc201" hidden="true" edited="false" width="80"/>  
				<odin:gridColumn header="内容2"          dataIndex="hkc202" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容3"          dataIndex="hkc203" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容4"          dataIndex="hkc204" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容5"          dataIndex="hkc205" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容6"          dataIndex="hkc206" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容7"          dataIndex="hkc207" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
	</div>
</div>

<script>
	Ext.onReady(function(){
		loadme();
		var aac001='<%=request.getParameter("aac001") %>';
		if(aac001!='null'){
			document.all.aac001.value=aac001;
			openApplyInfoList();
		}
	});
</script>

</odin:base>
</body>
</html>

