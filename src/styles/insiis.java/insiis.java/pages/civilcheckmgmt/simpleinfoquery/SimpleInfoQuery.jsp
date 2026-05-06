<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>村社区接口数据查询</title>
<odin:head/>
<script type="text/javascript" src="SimpleInfoQuery.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>
<script type="text/javascript" src="queryInfoStub.js"></script>

<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:hidden property="aac001"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="hkc142"/>
<div id="div_basic" style="display:none;">
	<odin:groupBox title="基本信息">
		<table>
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:textEdit property="aac003" label="姓名" readonly="true"/>
			<odin:textEdit property="aae135" label="身份证" readonly="true"/>
		</tr>
		</table>
	</odin:groupBox>
</div>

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
		<odin:gridWithPagingTool property="grid0" url="/common/pageQueryAction.do?method=query" width="772" height="150" autoFill="false" >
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

<div id="div_interface" style="display:none;">
	<odin:groupBox title="接口信息">
		<table>
			<odin:tabLayOut></odin:tabLayOut>
			<tr>
				<odin:select property="hkc002" label="是否有养老金额发放" data="['0','否'],['1','是'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="hkc003" label="是否有失业金额发放" data="['0','否'],['1','是'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="hkc004" label="车辆情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
				<odin:numberEdit property="hkc004_count" label="车辆数量"  readonly="true"></odin:numberEdit>
			</tr>
			<tr>
				<odin:select property="hkc005" label="购房情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
				<odin:numberEdit property="hkc005_count" label="房产数量"  readonly="true"></odin:numberEdit>
			</tr>
			<tr>
				<odin:select property="hkc006" label="住房公积金情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="hkc007" label="工商登记情况" data="['0','无'],['1','有'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			</tr>
			<tr>
				<odin:select property="hkc008" label="银行存款情况" data="['0','否'],['1','是'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
				<odin:select property="hkc064" label="股票" data="['0','否'],['1','是'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
				<odin:select property="hkc065" label="基金" data="['0','否'],['1','是'],['2','暂无信息']" editor="false" readonly="true"></odin:select>
			</tr>
		</table>
	</odin:groupBox>
</div>

<div id="div_jkxx" >
	<odin:panel title="接口信息" property="panel1" contentEl="div1" collapsible="true" collapsed="false" frame="true"/>
	<div id="div1"> 
		<odin:gridWithPagingTool property="grid1" url="/common/pageQueryAction.do?method=query" width="772" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="sb_hkc201"/>
				<odin:gridDataCol name="sb_hkc202"/>
				<odin:gridDataCol name="cg_"/>
				<odin:gridDataCol name="cg_num"/>
				<odin:gridDataCol name="fg_"/>
				<odin:gridDataCol name="fg_num"/>
				<odin:gridDataCol name="gj_"/>
				<odin:gridDataCol name="gs_"/>
				<odin:gridDataCol name="gs_"/>
				<odin:gridDataCol name="yh_" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="姓名"       dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份号码"    dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="养老金发放"       dataIndex="sb_hkc201" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="失业金发放"       dataIndex="sb_hkc202" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="车辆情况"       dataIndex="cg_" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="车辆数量"       dataIndex="cg_num" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="房产情况"       dataIndex="fg_" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="房产数量"       dataIndex="fg_num" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="住房公积金情况"       dataIndex="gj_" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="工商登记情况"       dataIndex="gs_" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="银行存款情况"       dataIndex="yh_" hidden="false" edited="false" width="60" isLast="true"/>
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

</odin:base>
<script>
	Ext.onReady(function(){
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
		document.all.hkc001.value='<%=request.getParameter("hkc001")%>';
		document.all.hkc142.value='<%=request.getParameter("hkc142")%>';
	    var aac001=document.all.aac001.value;
	    var hkc001=document.all.hkc001.value;
	    var hkc142=document.all.hkc142.value;
	    if(hkc001!="null"&&hkc001!=""){
	    	queryIn();
	    }else{
		    if(aac001!="null"&&aac001!=""){
				odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
				                   {'personId':aac001},
				                   intelligentSearch_setPersonDetails,
				                   null);
		    }
	    }
	});
</script>
</body>
</html>

