<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品维护</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<tags:BasicExcelReadAndExp/>
<script type="text/javascript" src="MedicineCatalogMgmt.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicExcelReadAndExp/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="doAdd" isLast="true" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="doAdd" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%" >
<tr><td>
<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr>
		<odin:textEdit property="sake001" label="中心编码" />  
      	<odin:textEdit property="sake002" label="中心名称" />	
	 	<odin:select property="aka046" codeType="aka046"   label="监控标记" filter="aaa105 in('0','1')" />
   	</tr>
   	<tr> 
   	 	<odin:textEdit property="seke039" label="拼音简码" />  
	 	<odin:select property="saka065" label="自付分类" codeType="AKA065" />    
     	<odin:select property="sybz" label="使用标志"  data="['0','医疗'],['1','工伤'],['2','生育'],['3','居民医保'],['4','居民医保儿童']" /> 
   	</tr> 
   	<tr>	
   		<odin:select property="saka063" label="收费类别" codeType="AKA063"  filter=" aaa102  in(100,200,300)"  colspan="2"/>  
    	<odin:select property="saae100" label="状态" codeType="aae100"    colspan="2" value="1"/>  
    	<odin:select property="aka047" label="目录属性" codeType="aka047"    colspan="2" value="2"/>  
   	</tr>
   	<tr>
        <odin:textEdit property="aka043" label="招标通用名" />
        <odin:textEdit property="aka061" label="招标商品名" />
        <odin:textEdit property="eke001" label="生产厂家" />
   	</tr>	
	<tr>	
		<odin:select property="aka039"  label="目录范围" codeType="AKA039" colspan="2" size="24" /> 
      	<odin:select property="aka038"  label="中心是否显示" codeType="AKA038" /> 
        <odin:select property="aka034"  label="复方是否支付" codeType="AKA034" />
   </tr>
   <tr>
		<odin:dateEdit property="aae030_1" label="有效时间点" onkeydown="doTab(this)" onblur="doTime(this)" size="24" />
		<td colspan="5">
    	<table>
    	<tr>
			<odin:dateEdit property="aae030_bg" label="生效时间" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
			<odin:dateEdit property="aae030_ed" label="-" size="20"    onkeydown="doTab(this)" onblur="doTime(this)" />
			<td width="23"></td>
		</tr>
		</table>
	</tr>
   <tr>
		<odin:select property="eke007" label="限制分类" codeType="EKE007" size="24" />
		<td colspan="5">
    	<table>
    	<tr>
			<odin:dateEdit property="aae036_bg" label="经办时间" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
			<odin:dateEdit property="aae036_ed" label="-" size="20" onkeydown="doTab(this)" onblur="doTime(this)" />
			<td width="23"></td>
			<td align="right" colspan="1" ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		</tr>
		</table>
	</tr>
</table>
</odin:groupBox>
</td>
</tr>
	<odin:hidden property="seke040"/>
	<odin:hidden property="seke013"/>
</table>

<odin:window id="window" width="750" height="450" title="药品明细" src="/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp"></odin:window>
<odin:gridSelectColJs name="aka063" codeType="AKA063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake004" codeType="AKE004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke001" codeType="EKE001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka046" codeType="AKA046"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka0651" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka0652" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka0653" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka0654" codeType="AKA065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka0655" codeType="AKA065"></odin:gridSelectColJs>

<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出EXCEL" isLast="true" handler="expMyExcel" tooltip="导出EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="查询结果" isFirstLoadData="false" rowDbClick="doRDbClick" autoFill="false" forceNoScroll="false" 
	  width="768" height="350"  pageSize="200" url="/common/pageQueryAction.do?method=query">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="aka046" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="gam001" />
	  <odin:gridDataCol name="aka042" />
	  <odin:gridDataCol name="aka041" />
	  <odin:gridDataCol name="eke013" />
	  <odin:gridDataCol name="ake002" />
	  <odin:gridDataCol name="aka043" />
	  <odin:gridDataCol name="aka061" />
	  <odin:gridDataCol name="aka040" />
	  <odin:gridDataCol name="aka070" />
	  <odin:gridDataCol name="aka065" />
	  <odin:gridDataCol name="aka057" />
	  <odin:gridDataCol name="aka0651" />
	  <odin:gridDataCol name="aka0571" />
	  <odin:gridDataCol name="aka0655" />
	  <odin:gridDataCol name="aka0575" />
	  <odin:gridDataCol name="aka0652" />
	  <odin:gridDataCol name="aka0572" />
	  <odin:gridDataCol name="aka0653" />
	  <odin:gridDataCol name="aka0573" />
	  <odin:gridDataCol name="aka0654" />
	  <odin:gridDataCol name="aka0574" />
	  <odin:gridDataCol name="aka022" />
	  <odin:gridDataCol name="ala011" />
	  <odin:gridDataCol name="ama011" />
	  <odin:gridDataCol name="aka033" />
	  <odin:gridDataCol name="aka035" />
	  <odin:gridDataCol name="eke047" />
	  <odin:gridDataCol name="eke004" />
	  <odin:gridDataCol name="eke039" />
	  <odin:gridDataCol name="eke040" />
	  <odin:gridDataCol name="aka063" />
	  <odin:gridDataCol name="aka070" />
	  <odin:gridDataCol name="aka074" />
	  <odin:gridDataCol name="aka052" />
	  <odin:gridDataCol name="aka068" />
	  <odin:gridDataCol name="ake004" />
	  <odin:gridDataCol name="aka044" />
	  <odin:gridDataCol name="eke001" />
	  <odin:gridDataCol name="aae100" />
	  <odin:gridDataCol name="eke003" />
	  <odin:gridDataCol name="eke005" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae036" />	
	  <odin:gridDataCol name="aaz231" />
	  <odin:gridDataCol name="aae013" /> 
	  <odin:gridDataCol name="aka039" />  
	  <odin:gridDataCol name="aka038" />  
	  <odin:gridDataCol name="aka034" />  
	  <odin:gridDataCol name="aka059" />  
	  <odin:gridDataCol name="stop" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="省统一编码" dataIndex="ake001" width="120"/>
	  <odin:gridColumn  header="13位编码" dataIndex="eke013" width="120"/>
	  <odin:gridColumn  header="药品中心名称" dataIndex="ake002" width="100"/>
	  <odin:gridColumn  header="药品国家编码" dataIndex="gam001" width="100"/>
	  <odin:gridColumn  header="中心剂型" dataIndex="aka070" width="80"/> 
	  <odin:gridColumn  header="职保分类" dataIndex="aka065" editor="select" codeType="AKA065" width="80"/> 
	  <odin:gridColumn  header="职保比例" dataIndex="aka057" width="80"/> 
	  <odin:gridColumn  header="合保分类" dataIndex="aka0655" editor="select" codeType="AKA065" width="80"/> 
      <odin:gridColumn  header="合保比例" dataIndex="aka0575" width="80"/>
	  <odin:gridColumn  header="离休分类" dataIndex="aka0651" editor="select" codeType="AKA065" width="80"/> 
	  <odin:gridColumn  header="离休比例" dataIndex="aka0571" width="80"/> 
	  <odin:gridColumn  header="老办法分类" dataIndex="aka0652" editor="select" codeType="AKA065" width="80"/> 
	  <odin:gridColumn  header="老办法比例" dataIndex="aka0572" width="80"/> 
	  <odin:gridColumn  header="工伤分类" dataIndex="aka0653" editor="select" codeType="AKA065" width="80"/> 
	  <odin:gridColumn  header="工伤比例" dataIndex="aka0573" width="80"/> 
	  <odin:gridColumn  header="生育分类" dataIndex="aka0654" editor="select" codeType="AKA065" width="80"/> 
	  <odin:gridColumn  header="生育比例" dataIndex="aka0574" width="80"/> 
	  <odin:gridColumn  header="职保" dataIndex="aka022" editor="text" width="60"/> 
	  <odin:gridColumn  header="工伤" dataIndex="ala011" editor="text" width="60"/> 
	  <odin:gridColumn  header="生育" dataIndex="ama011" editor="text" width="60"/> 
	  <odin:gridColumn  header="合保" dataIndex="aka033" editor="text" width="60"/> 
	  <odin:gridColumn  header="合保儿童" dataIndex="aka035" editor="text" width="60"/> 
	  <odin:gridColumn  header="监控标记" dataIndex="aka046" codeType="AKA046" editor="select" width="60"/> 
	  <odin:gridColumn  header="招标通用名" dataIndex="aka043" width="120"/>
	  <odin:gridColumn  header="招标剂型" dataIndex="aka040" width="60"/>
	  <odin:gridColumn  header="招标规格" dataIndex="aka074" width="60"/>
	  <odin:gridColumn  header="招标商品名" dataIndex="aka061" width="120"/>
	  <odin:gridColumn  header="生产厂家" dataIndex="eke001"  width="180"/>
	  <odin:gridColumn  header="包装材质" dataIndex="aka042"  width="50"/>
	  <odin:gridColumn  header="转换比"   dataIndex="aka041"  width="50"/>
	  <odin:gridColumn  header="参考价格" dataIndex="aka068" width="80"/>	 
	  <odin:gridColumn  header="限制标记" dataIndex="eke047" width="80"/> 
	  <odin:gridColumn  header="批次" dataIndex="eke004" width="80"/>
	  <odin:gridColumn  header="拼音简码" dataIndex="eke039" width="80"/>
	  <odin:gridColumn  header="生效时间" dataIndex="aae030" width="80"/>
	  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="目录范围" dataIndex="aka039" width="80"/>
	  <odin:gridColumn  header="中心是否显示" dataIndex="aka038" width="80"/>
	  <odin:gridColumn  header="复方是否支付" dataIndex="aka034" width="80"/>
	  <odin:gridColumn  header="状态" dataIndex="aae100" codeType="AAE100" editor="select" width="60"/>
	  <odin:gridColumn  header="单位" dataIndex="aka052" width="60"/>
	  <odin:gridColumn  header="五笔助记码" dataIndex="eke040" hidden="true" width="80"/>  
	  <odin:gridColumn  header="收费类别" dataIndex="aka063" codeType="AKA063" editor="select" width="60"/>
	  <odin:gridColumn  header="产地属性" dataIndex="ake004" hidden="true" codeType="AKE004" editor="select" width="60"/>
	  <odin:gridColumn  header="用法" dataIndex="eke003" hidden ="true" width="60"/>
	  <odin:gridColumn  header="招标编码" dataIndex="aka044" width="60"/>
	  <odin:gridColumn  header="批准文号" dataIndex="eke005" width="60"/>
	  <odin:gridColumn  header="经办人" dataIndex="aae011" width="60"/>
	  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="60"/>
	  <odin:gridColumn  header="社保目录ID" hidden="true" dataIndex="aaz231" width="60"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" width="60" />
	  <odin:gridColumn  header="业务操作备注" dataIndex="aka059" width="60"  />
	  <odin:gridColumn  header="停止" dataIndex="stop" width="60" renderer="openToStop" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>			
</odin:gridWithPagingTool>
<script>
Ext.onReady(function(){
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
	document.all.aae030_1.value=sysdate;
});

</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

