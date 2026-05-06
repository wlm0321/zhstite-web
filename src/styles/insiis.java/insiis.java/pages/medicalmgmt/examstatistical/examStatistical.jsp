<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>体检数据统计</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="examStatistical.js"></script>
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
			              <odin:dateEdit property="aae030bg" label="结算时间" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
			       <odin:select property="aab301" codeType="AAB301" label="医疗机构统筹区" disabled="false" filter="aaa102 in ('330402','330411')" size="10"   ></odin:select>
			   	</tr>
			   <tr>
				  <odin:select property="aae140" label="险种" codeType="AAE140" filter="aaa102 in ('20','25')" size="12"/>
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
	<odin:gridDataCol name="aab301"/>
  	<odin:gridDataCol name="aaz107"/>
   	<odin:gridDataCol name="aae044"/>
  	<odin:gridDataCol name="rc" />
  	<odin:gridDataCol name="fy" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="医院统筹区" dataIndex="aab301" width="80" codeType="aab301" editor="select" edited="false"/>
   	<odin:gridColumn  header="医院编码" dataIndex="aaz107" width="100"/>  
  	<odin:gridColumn  header="医院名称" dataIndex="aae044" width="240"/>
   	<odin:gridColumn  header="人次" dataIndex="rc" width="80"/>
  	<odin:gridColumn  header="费用" dataIndex="fy" width="80" isLast="true"/>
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

