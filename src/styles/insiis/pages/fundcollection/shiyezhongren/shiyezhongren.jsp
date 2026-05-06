<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工资档案明细修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="shiyezhongren.js"></script>
<script type="text/javascript" src="getAc20Stub.js"></script>
<script defer="defer" language="javascript"> 

</script>
<style >
#div1{
	z-index:1;
	left:0px;
 	top:0px;
	position:absolute;
}
#div2{
 	position:absolute;
 	left:0px;
	top:53px;
	z-index:1;
}
#g_div1{
	
 	position:absolute;
 	left:0px;
	top:0px;
	z-index:2;
}
#g_div2{
 	position:absolute;
 	left:0px;
	top:0px;
	z-index:1;
}
#g_div3{
 	position:absolute;
 	left:0px;
	top:0px;
	z-index:1;
}
#div33{
 	position:absolute;
 	left:0px;
	top:200px;
	background-color:"CAFFFF";
	z-index:3;
	filter:alpha(Opacity=80);-moz-opacity:0.5;opacity: 0.5;
}
#g_div4{
 	position:absolute;
 	left:0px;
	top:0px;
	z-index:1;
}
#g_div5{
 	position:absolute;
 	left:0px;
	top:0px;
	z-index:1;
}
</style>
</head>
<body>

<odin:base>  
<div id="div1">
	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:buttonForToolBar text="当前账户" handler="showgrid1"/>			
		<odin:buttonForToolBar text="缴费基数生成缴费明细" handler="showgrid3"/>
		<odin:buttonForToolBar text="账户总明细" handler="showgrid4"/>
		<odin:buttonForToolBar text="预览最终数据" handler="showgrid5"/>
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>
	</div>
<div id="div2">	
	<odin:form action="/com/insigma/siis/local/module/fundcollection/shiyezhongren/SaveAction.do?method=save" method="post">
	<odin:hidden property="aac001"/>
	<odin:hidden property="aae135"/>
	<odin:hidden property="eac001"/>
	<odin:hidden property="aac003"/>
	<odin:hidden property="gridData"/>
	<odin:hidden property="aaz159_10"/>
	<odin:hidden property="aaz157_10"/>
	<odin:hidden property="aaz001_10"/>
	<odin:hidden property="aaz159_11"/>
	<odin:hidden property="aaz157_11"/>
	<odin:hidden property="aaz001_11"/>	
	<odin:hidden property="flag"/>	
	</odin:form>
<div id="div33" style="display:none">
	<odin:groupBox title="请填写参数后确定">
	<table width="799">
		<tr>
			<odin:textEdit property="aae001" label="年份" onchange="aae001onchange()"/>
			<odin:select property="aae140" codeType="AAE140" label="险种"></odin:select>
			<odin:textEdit property="aab001" label="单位编号"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae041" label="开始时间"></odin:textEdit>
			<odin:textEdit property="aae042" label="结束时间"></odin:textEdit>
			<odin:textEdit property="aic020" label="缴费基数"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae020" label="单位缴费"></odin:textEdit>
			<odin:textEdit property="aae021" label="单位划账"></odin:textEdit>
			<odin:textEdit property="aae022" label="个人缴费"></odin:textEdit>
		</tr>
		<tr>
			<odin:textEdit property="aae023" label="个人划账"></odin:textEdit>
			<odin:textEdit property="aae024" label="财政缴费"></odin:textEdit>
			<odin:textEdit property="aae025" label="其他缴费"></odin:textEdit>
		</tr>
		<tr align="center">
			<td colspan="3"><input type="button" size="50" value="确定" onclick="adddiv33true()" /></td>
			<td colspan="3"><input type="button" size="50" value="取消" onclick="adddiv33flase()" /></td>
		</tr>
	</table>
	</odin:groupBox>
</div>
<div id="g_div1">
	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="参考全部当前账户不同时间" handler="getGrid1_qb"  ></odin:buttonForToolBar>
				<odin:buttonForToolBar text="参考事业当前账户" handler="getGrid1_sy"  ></odin:buttonForToolBar>
		 		<odin:buttonForToolBar text="参考企业当前账户" handler="getGrid1_qy"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>	 
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridWithPagingTool  property="grid1" title="当前账户" height="450" width="799" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topToolBar="myToolBar1" rowDbClick="liulan">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae001" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="aae041" />
			<odin:gridDataCol name="aae042" />
			<odin:gridDataCol name="aae058" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="对应费款所属期" width="100" dataIndex="aae001"  edited="false" />	
			<odin:gridColumn header="险种" width="100" dataIndex="aae140" editor="select" edited="false" codeType="AAE140" />		
			<odin:gridColumn header="单位编码" width="100" dataIndex="aab001"  edited="false" />
			<odin:gridColumn header="缴费月数" width="100" dataIndex="eac003"  edited="false" />
			<odin:gridColumn header="人员缴费基数" width="100" dataIndex="aic020"  edited="false" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020"  edited="false" />
			<odin:gridColumn header="单位应缴划账户金额" width="100" dataIndex="aae021"  edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022"  edited="false" />
			<odin:gridColumn header="个人应缴划账金额" width="100" dataIndex="aae023" edited="false" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024"  edited="false" />
			<odin:gridColumn header="财政应拨款划账户金额" width="100" dataIndex="aae025"  edited="false" />
			<odin:gridColumn header="其他来源一应缴金额" width="100" dataIndex="aae026"  edited="false" />
			<odin:gridColumn header="其他来源一应缴划账户金额" width="100" dataIndex="aae027"  edited="false" />
			<odin:gridColumn header="其他来源二应缴金额" width="100" dataIndex="aae028"  edited="false" />
			<odin:gridColumn header="其他来源二应缴划账户金额" width="100" dataIndex="aae029"  edited="false" />
			<odin:gridColumn header="开始" width="100" dataIndex="aae041"  edited="false" hidden="true"/>
			<odin:gridColumn header="结束" width="100" dataIndex="aae042"  edited="false" hidden="true"/>
			<odin:gridColumn header="总金额" width="100" dataIndex="aae058"  edited="false" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>
	</odin:gridWithPagingTool>
	 </div>
	 <div id="g_div2">
	 <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa115" codeType="AAA115"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac002" codeType="EAC002"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
	<odin:gridWithPagingTool  property="grid2" title="账户年明细" height="450" width="799"
			autoFill="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz223" />
			<odin:gridDataCol name="eaz058" />
			<odin:gridDataCol name="eaz035" />
			<odin:gridDataCol name="aaa027" />
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="aae003" />
			<odin:gridDataCol name="aaa115" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac002" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="aae058" />
			<odin:gridDataCol name="eac066" />
			<odin:gridDataCol name="aac013" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aae017" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aae078" />
			<odin:gridDataCol name="aae079" />
			<odin:gridDataCol name="aae300" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="eaz137" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid2" dataIndex="check" editor="checkbox" edited="true"/>
			<odin:gridColumn header="人员应征明细id" width="100" dataIndex="aaz223" hidden="true" edited="false" />
			<odin:gridColumn header="缴费结算单id" width="100" dataIndex="eaz058" hidden="true" edited="false" />
			<odin:gridColumn header="结算号凭证号" width="100" dataIndex="eaz035" hidden="true" edited="false" />
			<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" hidden="true" edited="false" />
			<odin:gridColumn header="费款所属期" width="100" dataIndex="aae002"  edited="false" />
			<odin:gridColumn header="对应费款所属期" width="100" dataIndex="aae003"  edited="false" />
			<odin:gridColumn header="应缴类型" width="100" dataIndex="aaa115" editor="select" edited="false" codeType="AAA115" />
			<odin:gridColumn header="征收方式" width="100" dataIndex="aab033" editor="select" edited="false" codeType="AAB033" />
			<odin:gridColumn header="人员id" width="100" dataIndex="aac001" hidden="true" edited="false" />
			<odin:gridColumn header="组织id" width="100" dataIndex="aaz001" hidden="true" edited="false" />
			<odin:gridColumn header="险种类型" width="100" dataIndex="aae140" editor="select" edited="false" codeType="AAE140" />
			<odin:gridColumn header="人员应征明细类型" width="100" dataIndex="eac002" editor="select" edited="false" codeType="EAC002" />
			<odin:gridColumn header="缴费月数" width="100" dataIndex="eac003"  edited="false" />
			<odin:gridColumn header="人员缴费基数" width="100" dataIndex="aic020"  edited="false" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020"  edited="false" />
			<odin:gridColumn header="单位应缴划账户金额" width="100" dataIndex="aae021"  edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022"  edited="false" />
			<odin:gridColumn header="个人应缴划账金额" width="100" dataIndex="aae023"  edited="false" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024"  edited="false" />
			<odin:gridColumn header="财政应拨款划账户金额" width="100" dataIndex="aae025"  edited="false" />
			<odin:gridColumn header="其他来源一应缴金额" width="100" dataIndex="aae026"  edited="false" />
			<odin:gridColumn header="其他来源一应缴划账户金额" width="100" dataIndex="aae027"  edited="false" />
			<odin:gridColumn header="其他来源二应缴金额" width="100" dataIndex="aae028"  edited="false" />
			<odin:gridColumn header="其他来源二应缴划账户金额" width="100" dataIndex="aae029"  edited="false" />
			<odin:gridColumn header="总金额" width="100" dataIndex="aae058"  edited="false" />
			<odin:gridColumn header="参保身份" width="100" dataIndex="eac066" editor="select" edited="false" codeType="EAC066"/>
			<odin:gridColumn header="用工形式" width="100" dataIndex="aac013" editor="select" edited="false" codeType="AAC013"/>
			<odin:gridColumn header="人员保险明细id" width="100" dataIndex="aaz157" hidden="true" edited="false" />
			<odin:gridColumn header="人员参保关系id" width="100" dataIndex="aaz159"  edited="false" />
			<odin:gridColumn header="征缴规则参数id" width="100" dataIndex="aaz289" editor="select" edited="false" codeType="AAZ289" />
			<odin:gridColumn header="核销标志" width="100" dataIndex="aae017" editor="select" edited="false" codeType="AAE017"/>
			<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" editor="select" edited="false" codeType="EZD001" />
			<odin:gridColumn header="事件id" width="100" dataIndex="aaz308" hidden="true" edited="false" />
			<odin:gridColumn header="足额到账标志" width="100" dataIndex="aae078" editor="select" edited="false" codeType="AAE078"/>
			<odin:gridColumn header="足额到账年月" width="100" dataIndex="aae079"  edited="false" />
			<odin:gridColumn header="一次性缴费标识" width="100" dataIndex="aae300"  edited="false" />
			<odin:gridColumn header="业务类型" width="100" dataIndex="aaa121" editor="select" edited="false" codeType="AAA121"/>
			<odin:gridColumn header="预划标志" width="50" dataIndex="eaz137" hidden="false" edited="true" editor="number" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:gridWithPagingTool>
	 </div>

	<div id="g_div3">
	<odin:toolBar property="myToolBar3">
					<odin:fill></odin:fill>
					<odin:buttonForToolBar text="参考所选比例划账" handler="setgrid3_jshz"  ></odin:buttonForToolBar>
					<odin:buttonForToolBar text="增加一行" handler="adddiv3"  ></odin:buttonForToolBar>
					<odin:buttonForToolBar text="事业生成明细" handler="qiyefanzhang"  ></odin:buttonForToolBar>
			 		<odin:buttonForToolBar text="企业生成明细" handler="shiyefanzhang"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>	 
	 
	 <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:editgrid  property="grid3" topBarId="myToolBar3" title="缴费基数生成缴费明细" height="450" width="785"
			autoFill="false" url="/common/pageQueryAction.do?method=query" cellDbClick="opergrid3">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aae001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aae041" />
			<odin:gridDataCol name="aae042" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid3" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="年份" width="50" onKeyDown="opergrid3"  dataIndex="aae001"  editor="number" edited="true"  />
			<odin:gridColumn header="翻账险种" width="80" onKeyDown="opergrid3"  dataIndex="aae140"  editor="select" edited="true" codeType="AAE140" />
			<odin:gridColumn header="单位编码" width="80" onKeyDown="opergrid3"  dataIndex="aab001"  edited="true" editor="text" />	
			<odin:gridColumn header="开始时间" width="70" onKeyDown="opergrid3" dataIndex="aae041" editor="number" edited="true" />		
			<odin:gridColumn header="结束时间" width="70" onKeyDown="opergrid3" dataIndex="aae042"  editor="number" edited="true"  />
			<odin:gridColumn header="人员缴费基数" width="80" onKeyDown="opergrid3" dataIndex="aic020" editor="number" edited="true" />
			<odin:gridColumn header="单位应缴金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae020" editor="text" edited="true" />
			<odin:gridColumn header="单位应缴划账户金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae021" editor="text" edited="true" />
			<odin:gridColumn header="个人应缴金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae022" editor="text" edited="true" />
			<odin:gridColumn header="个人应缴划账金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae023" editor="text" edited="true"  />
			<odin:gridColumn header="财政应拨款金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae024"  editor="text" edited="true" />
			<odin:gridColumn header="财政应拨款划账户金额比例" width="80" onKeyDown="opergrid3" dataIndex="aae025" isLast="text"  editor="text" edited="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	 </div>
	 
	 <div id="g_div4">
	 <odin:toolBar property="myToolBar4">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="事业生成明细" handler="shiyefanzhang"  ></odin:buttonForToolBar>
		 		<odin:buttonForToolBar text="企业生成明细" handler="qiyefanzhang"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
	 <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa115" codeType="AAA115"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac002" codeType="EAC002"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
	<odin:gridWithPagingTool  property="grid4" title="账户总明细" height="450" width="799" 
	topToolBar="myToolBar4" pageSize="2000"
			autoFill="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz223" />
			<odin:gridDataCol name="eaz058" />
			<odin:gridDataCol name="eaz035" />
			<odin:gridDataCol name="aaa027" />
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="aae003" />
			<odin:gridDataCol name="aaa115" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac002" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="aae058" />
			<odin:gridDataCol name="eac066" />
			<odin:gridDataCol name="aac013" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aae017" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aae078" />
			<odin:gridDataCol name="aae079" />
			<odin:gridDataCol name="aae300" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="eaz137" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid4" dataIndex="check" editor="checkbox" edited="true"/>
			<odin:gridColumn header="人员应征明细id" width="100" dataIndex="aaz223" hidden="true" edited="false" />
			<odin:gridColumn header="缴费结算单id" width="100" dataIndex="eaz058" hidden="true" edited="false" />
			<odin:gridColumn header="结算号凭证号" width="100" dataIndex="eaz035" hidden="true" edited="false" />
			<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" hidden="true" edited="false" />
			<odin:gridColumn header="费款所属期" width="100" dataIndex="aae002"  edited="false" />
			<odin:gridColumn header="对应费款所属期" width="100" dataIndex="aae003"  edited="false" />
			<odin:gridColumn header="应缴类型" width="100" dataIndex="aaa115" editor="select" edited="false" codeType="AAA115" />
			<odin:gridColumn header="征收方式" width="100" dataIndex="aab033" editor="select" edited="false" codeType="AAB033" />
			<odin:gridColumn header="人员id" width="100" dataIndex="aac001" hidden="true" edited="false" />
			<odin:gridColumn header="组织id" width="100" dataIndex="aaz001" hidden="true" edited="false" />
			<odin:gridColumn header="险种类型" width="100" dataIndex="aae140" editor="select" edited="false" codeType="AAE140" />
			<odin:gridColumn header="人员应征明细类型" width="100" dataIndex="eac002" editor="select" edited="false" codeType="EAC002" />
			<odin:gridColumn header="缴费月数" width="100" dataIndex="eac003"  edited="false" />
			<odin:gridColumn header="人员缴费基数" width="100" dataIndex="aic020"  edited="false" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020"  edited="false" />
			<odin:gridColumn header="单位应缴划账户金额" width="100" dataIndex="aae021"  edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022"  edited="false" />
			<odin:gridColumn header="个人应缴划账金额" width="100" dataIndex="aae023"  edited="false" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024"  edited="false" />
			<odin:gridColumn header="财政应拨款划账户金额" width="100" dataIndex="aae025"  edited="false" />
			<odin:gridColumn header="其他来源一应缴金额" width="100" dataIndex="aae026"  edited="false" />
			<odin:gridColumn header="其他来源一应缴划账户金额" width="100" dataIndex="aae027"  edited="false" />
			<odin:gridColumn header="其他来源二应缴金额" width="100" dataIndex="aae028"  edited="false" />
			<odin:gridColumn header="其他来源二应缴划账户金额" width="100" dataIndex="aae029"  edited="false" />
			<odin:gridColumn header="总金额" width="100" dataIndex="aae058"  edited="false" />
			<odin:gridColumn header="参保身份" width="100" dataIndex="eac066" editor="select" edited="false" codeType="EAC066"/>
			<odin:gridColumn header="用工形式" width="100" dataIndex="aac013" editor="select" edited="false" codeType="AAC013"/>
			<odin:gridColumn header="人员保险明细id" width="100" dataIndex="aaz157" hidden="true" edited="false" />
			<odin:gridColumn header="人员参保关系id" width="100" dataIndex="aaz159"  edited="false" />
			<odin:gridColumn header="征缴规则参数id" width="100" dataIndex="aaz289" editor="select" edited="false" codeType="AAZ289" />
			<odin:gridColumn header="核销标志" width="100" dataIndex="aae017" editor="select" edited="false" codeType="AAE017"/>
			<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" editor="select" edited="false" codeType="EZD001" />
			<odin:gridColumn header="事件id" width="100" dataIndex="aaz308" hidden="true" edited="false" />
			<odin:gridColumn header="足额到账标志" width="100" dataIndex="aae078" editor="select" edited="false" codeType="AAE078"/>
			<odin:gridColumn header="足额到账年月" width="100" dataIndex="aae079"  edited="false" />
			<odin:gridColumn header="一次性缴费标识" width="100" dataIndex="aae300"  edited="false" />
			<odin:gridColumn header="业务类型" width="100" dataIndex="aaa121" editor="select" edited="false" codeType="AAA121"/>
			<odin:gridColumn header="预划标志" width="50" dataIndex="eaz137" hidden="false" edited="true" editor="number" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:gridWithPagingTool>
	
	 </div>
	 <div id="g_div5">
	 <odin:toolBar property="myToolBar5">
				<odin:fill></odin:fill>
		 		<odin:buttonForToolBar text="保存" handler="save"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
	 <odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa115" codeType="AAA115"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac002" codeType="EAC002"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aae078" codeType="AAE078"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa121" codeType="AAA121"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aac013" codeType="AAC013"></odin:gridSelectColJs>
	 <odin:gridSelectColJs name="aaa027" codeType="AAA027"></odin:gridSelectColJs>
	<odin:editgrid  property="grid5" title="预览最终" height="450" width="799" topBarId="myToolBar5"
			autoFill="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aaz223" />
			<odin:gridDataCol name="eaz058" />
			<odin:gridDataCol name="eaz035" />
			<odin:gridDataCol name="aaa027" />
			<odin:gridDataCol name="aae002" />
			<odin:gridDataCol name="aae003" />
			<odin:gridDataCol name="aaa115" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="eac002" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="aae058" />
			<odin:gridDataCol name="eac066" />
			<odin:gridDataCol name="aac013" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aaz289" />
			<odin:gridDataCol name="aae017" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aaz308" />
			<odin:gridDataCol name="aae078" />
			<odin:gridDataCol name="aae079" />
			<odin:gridDataCol name="aae300" />
			<odin:gridDataCol name="aaa121" />
			<odin:gridDataCol name="eaz137" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid5" dataIndex="check" editor="checkbox" edited="true"/>
			<odin:gridColumn header="人员应征明细id" width="100" dataIndex="aaz223" hidden="true" edited="false" />
			<odin:gridColumn header="缴费结算单id" width="100" dataIndex="eaz058" hidden="true" edited="false" />
			<odin:gridColumn header="结算号凭证号" width="100" dataIndex="eaz035" hidden="true" edited="false" />
			<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" hidden="false" edited="true" editor="select" codeType="AAA027" />
			<odin:gridColumn header="业务期" width="100" dataIndex="aae002" editor="number" edited="true" />
			<odin:gridColumn header="对应费款所属期" width="100" dataIndex="aae003" editor="number" edited="true" />
			<odin:gridColumn header="应缴类型" width="100" dataIndex="aaa115" editor="select" edited="true" codeType="AAA115" />
			<odin:gridColumn header="征收方式" width="100" dataIndex="aab033" editor="select" edited="true" codeType="AAB033" />
			<odin:gridColumn header="人员id" width="100" dataIndex="aac001" hidden="true" editor="number" edited="true" />
			<odin:gridColumn header="人员id" width="100" dataIndex="aaz001" hidden="true" editor="number" edited="true" />
			<odin:gridColumn header="单位编码" width="80" dataIndex="aab001"   edited="true" />
			<odin:gridColumn header="险种类型" width="100" dataIndex="aae140" editor="number" editor="select" edited="true" codeType="AAE140" />
			<odin:gridColumn header="人员应征明细类型" width="100" dataIndex="eac002" editor="select" edited="true" codeType="EAC002" />
			<odin:gridColumn header="缴费月数" width="100" dataIndex="eac003" editor="number" edited="true" />
			<odin:gridColumn header="人员缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
			<odin:gridColumn header="单位应缴金额" width="100" dataIndex="aae020" editor="number" edited="true" />
			<odin:gridColumn header="单位应缴划账户金额" width="100" dataIndex="aae021" editor="number"  edited="true" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" editor="number" edited="true" />
			<odin:gridColumn header="个人应缴划账金额" width="100" dataIndex="aae023" editor="number" edited="true" />
			<odin:gridColumn header="财政应拨款金额" width="100" dataIndex="aae024" editor="number" edited="true" />
			<odin:gridColumn header="财政应拨款划账户金额" width="100" dataIndex="aae025" editor="number" edited="true" />
			<odin:gridColumn header="其他来源一应缴金额" width="100" dataIndex="aae026" editor="number" edited="true" />
			<odin:gridColumn header="其他来源一应缴划账户金额" width="100" dataIndex="aae027" editor="number" edited="true" />
			<odin:gridColumn header="其他来源二应缴金额" width="100" dataIndex="aae028" editor="number" edited="true" />
			<odin:gridColumn header="其他来源二应缴划账户金额" width="100" dataIndex="aae029" editor="number" edited="true" />
			<odin:gridColumn header="总金额" width="100" dataIndex="aae058" editor="number" edited="true" />
			<odin:gridColumn header="参保身份" width="100" dataIndex="eac066" editor="select" edited="true" codeType="EAC066"/>
			<odin:gridColumn header="用工形式" width="100" dataIndex="aac013" editor="select" edited="true" codeType="AAC013"/>
			<odin:gridColumn header="人员保险明细id" width="100" dataIndex="aaz157" hidden="true" editor="number" edited="false" />
			<odin:gridColumn header="人员参保关系id" width="100" dataIndex="aaz159" editor="number" edited="true" />
			<odin:gridColumn header="征缴规则参数id" width="100" dataIndex="aaz289" editor="select" edited="true" codeType="AAZ289" />
			<odin:gridColumn header="核销标志" width="100" dataIndex="aae017" editor="select" edited="true" codeType="AAE017"/>
			<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" editor="select" edited="true" codeType="EZD001" />
			<odin:gridColumn header="事件id" width="100" dataIndex="aaz308" hidden="true" editor="number" edited="true" />
			<odin:gridColumn header="足额到账标志" width="100" dataIndex="aae078" editor="select" edited="true" codeType="AAE078"/>
			<odin:gridColumn header="足额到账年月" width="100" dataIndex="aae079" editor="text"  edited="true" />
			<odin:gridColumn header="一次性缴费标识" width="100" dataIndex="aae300" editor="number" edited="true" />
			<odin:gridColumn header="业务类型" width="100" dataIndex="aaa121" editor="select" edited="true" codeType="AAA121"/>
			<odin:gridColumn header="预划标志" width="50" dataIndex="eaz137" hidden="false" edited="true" editor="number" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
		</odin:gridJsonData>
	</odin:editgrid>
	 </div>
</div>
</odin:base>
</body>
</html>



