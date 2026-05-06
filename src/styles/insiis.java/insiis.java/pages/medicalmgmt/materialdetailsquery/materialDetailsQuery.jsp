<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>材料明细查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="materialDetailsQuery.js"></script>
<table width="98%" >
<tr>
  <td>
      <odin:groupBox title="输入查询条件">
		<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo"   onblur="oncle(this)"
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="32" label="医院">		   
  		 	    </odin:select>	
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
				 
				 <td colspan="3">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="aae030bg" label="费用发生时间" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
			   	</tr>
			   <tr>
			      <odin:textEdit property="ake002" label="材料名称" size="32" />
				  <td></td><td></td>
				 <td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
  			   </tr>
 			</table>
		</odin:groupBox>
    </td>
</tr>
</table>

<odin:hidden property="aaz107"/>
<odin:hidden property="akb020"/>
<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" title="体检数据统计" topBarId="myToolBar1"  
		url="/common/pageQueryAction.do?method=query" sm="row" bbarId="pagetoolbar"
		pageSize="200" width="768" height="400" >
<odin:gridJsonDataModel>
  	<odin:gridDataCol name="aaz107"/>
   	<odin:gridDataCol name="aae044"/>
	<odin:gridDataCol name="ake005"/>
	<odin:gridDataCol name="ake006"/>
	<odin:gridDataCol name="ake001"/>
	<odin:gridDataCol name="ake002"/>
	<odin:gridDataCol name="aka052"/>
	<odin:gridDataCol name="aka074"/>
	<odin:gridDataCol name="eke001"/>
	<odin:gridDataCol name="aka088"/>
	<odin:gridDataCol name="ake007"/>
	<odin:gridDataCol name="aka068"/>
	<odin:gridDataCol name="akc226"/>
	<odin:gridDataCol name="aae019"/>
	<odin:gridDataCol name="eac001"/>
	<odin:gridDataCol name="aaz216"/>
	<odin:gridDataCol name="aae283" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
   	<odin:gridColumn  header="医院编码" dataIndex="aaz107" width="80"/>  
  	<odin:gridColumn  header="医院名称" dataIndex="aae044" width="160"/>
	<odin:gridColumn  header="材料医院编码" dataIndex="ake005" width="80"/>
	<odin:gridColumn  header="材料医院名称"  dataIndex="ake006" width="200"/>
	<odin:gridColumn  header="中心编码"  dataIndex="ake001" width="100"/>
   	<odin:gridColumn  header="中心名称"  dataIndex="ake002" width="120"/>
   	<odin:gridColumn  header="医院单位"  dataIndex="aka052" width="80"/>
    <odin:gridColumn  header="医院规格"  dataIndex="aka074" width="80"/>
  	<odin:gridColumn  header="医院产地"  dataIndex="eke001" width="120"/>
  	<odin:gridColumn  header="匹配价格"  dataIndex="aka088" width="60"/>
  	<odin:gridColumn  header="费用发生日期"  dataIndex="ake007" width="80"/>
  	<odin:gridColumn  header="费用发生价格"  dataIndex="aka068" width="80"/>
  	<odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
  	<odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
  	<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
  	<odin:gridColumn  header="结算流水号"  dataIndex="aaz216" width="80"/>
  	<odin:gridColumn  header="结算次序号"  dataIndex="aae283" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>
<script>	
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}	
Ext.onReady(function(){	
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
	document.all.aae030bg.value=sysdate;	
	document.all.aae030ed.value=sysdate;
});
</script>
</body>
</html>
<tags:SysParam/>

