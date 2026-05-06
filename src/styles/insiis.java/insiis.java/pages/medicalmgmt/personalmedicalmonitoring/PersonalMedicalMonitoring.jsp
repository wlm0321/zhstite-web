<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>个人就医行为监控</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/personalmedicalmonitoring/SaveAction.do?method=save" method="post">
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="PersonalMedicalMonitoring.js"></script>

<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%" >
<tr>
  <td>
      <odin:groupBox title="输入查询条件">
			<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo"   onblur="oncle(this)"
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="21" label="定点医疗机构">		   
  		 	     </odin:select>	
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
		
				 <td colspan="3">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="aae030bg" label="结算时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			              <odin:select property="aka063" label="费用类别" codeType="AKA063" size="18" colspan="1" /> 
			           </tr>			
			        </table>
			     </td>
			      
			   	   </tr>
			   <tr>
			     <odin:select property="akb023" label="定点机构类别" codeType="AKB023" size="18" colspan="1" /> 
			     <odin:select property="aka101" label="&nbsp;等级" codeType="AKA101"
							size="18" colspan="1" />
							 <td colspan="3">
			        <table>
			           <tr>
				 <odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'] ,['3','门诊规定病'],['4','家庭病床']"  label="业务类型"   size="14"></odin:select>
				   <odin:select property="eae0201" label="&nbsp;险种"     data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']  " size="10" colspan="1"/>
				      </tr>			
			        </table>
			     </td>
				   </tr>
				   <tr>
			 
				  <odin:textEdit property="zxbm" label="中心编码" size="18"/>
			 	 <odin:textEdit property="zxml" label="中心目录" size="18"/>
			 	 <td colspan="2">
			        <table>
			           <tr>
			 	  <odin:textEdit property="yybm" label="医院编码" size="18"/>
			 	 <odin:textEdit property="yyml" label="医院目录" size="18"/>
			</tr>			
			        </table>
			     </td>
			   </tr>
			   <tr>

			    
			     <odin:textEdit property="fyfscs" label="费用发生次数>=" size="18"/>
			      <odin:textEdit property="dj" label="单价>=" size="18"/>
			      	 <td colspan="2">
			        <table>
			           <tr>
			       <odin:textEdit property="je" label="金额>=" size="18"/>
			        <odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102!='4'"  size="8" value="2"/>
			     </tr>			
			        </table>
			     </td>
			    </tr>
			    <tr>
			     <td ><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			     </tr>
               <odin:hidden property="aaz107" />
               <odin:hidden property="aaz216" />
               <odin:hidden property="aae283" />
               <odin:hidden property="aac003" />
               <odin:hidden property="aae135" />
			   <odin:hidden property="akb020"/> 
			   <odin:hidden property="aaz217" />
			   <odin:hidden property="ake010" />	
			    <odin:hidden property="bcyl" />		
			    <odin:hidden property="flag" />			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

	 <odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出EXCEL"  handler="click" ></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="取消黑名单"  handler="click2" tooltip="取消黑名单"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="保存黑名单"  handler="click1" tooltip="保存黑名单" isLast="true" ></odin:buttonForToolBar>
 
</odin:toolBar>

<odin:gridSelectColJs name="eaz027" codeType="eaz027"></odin:gridSelectColJs>
	<odin:editgrid property="grid1"  topBarId="myToolBar"   bbarId="pagetoolbar"   title="查询结果"   width="768" height="360" rowDbClick="doDbClick1"  autoFill="false"  pageSize="100" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	   <odin:gridJsonDataModel>
    <odin:gridDataCol name="check" />  
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
    <odin:gridDataCol name="eaz027"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aae135"/>
   <odin:gridDataCol name="akc264"/>
   <odin:gridDataCol name="sbzf"/>
   <odin:gridDataCol name="ake029"/>
   <odin:gridDataCol name="ekb066"/>
      <odin:gridDataCol name="akb067"/>
   
   <odin:gridDataCol name="ekb065"  isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
 <odin:gridColumn  header="选择" width="40" gridName="grid1" dataIndex="check" header="selectall" editor="checkbox" edited="true"/>
   <odin:gridColumn  header="黑名单状态" dataIndex="eaz027" codeType="eaz027" editor="select" edited="false"  width="80"/>
  <odin:gridColumn   header="人员ID" dataIndex="aac001"   hidden="true" width="100"/>
   <odin:gridColumn   header="姓名" dataIndex="aac003"     width="100"/>
   <odin:gridColumn   header="社保编码" dataIndex="eac001"    edited="true" width="100"/>
   <odin:gridColumn   header="身份证号" dataIndex="aae135"    width="100"/>
   <odin:gridColumn   header="总费用" dataIndex="akc264"   width="100"/>
   <odin:gridColumn  header="社保支付" dataIndex="sbzf"  edited="true"  width="100"/>
   <odin:gridColumn  header="补充支付" dataIndex="ake029"    width="100"/>
   <odin:gridColumn  header="个人自费现金" dataIndex="ekb066"    width="100"/>
   <odin:gridColumn  header="个人自负现金" dataIndex="ekb065"    width="100"/>
   <odin:gridColumn  header="个人现金支付" dataIndex="akb067"    isLast="true"  width="100"/>

</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
		</odin:editgrid>
</odin:form>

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

