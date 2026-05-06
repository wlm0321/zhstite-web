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
<title>目录对比</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="DirectoryComparison.js"></script>


<table width="98%" >
<tr>
  <td><odin:groupBox title="输入查询条件">
				<table border="0" id="table1" align="center" width="100%"
					cellpadding="0" cellspacing="0">
						<tr>
						<td colspan="1">
						<table>
							<tr>

								<odin:select property="aae044" hideTrigger="true"
									displayField="value" minChars="2" onchange="getInfo"
									onblur="oncle(this)"
									url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
									editor="true" tpl="odin.showSelCodeFtl" size="21"
									label="定点医疗机构">
								</odin:select>
								<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
							</tr>
						</table>
						</td>
						<td colspan="3">
						<table>
							<tr>
						<tags:BasicPeopleInfoSimple inputWidth="130" />
						
						 <odin:dateEdit property="ake010bg" label="结算时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			              </tr>
						</table>
						</td>
						
				
						
						
							  
			             
			       
					</tr>
						
					<tr>
					<td colspan="4">
						<table>
							<tr>
						<odin:select property="akb023" label="定点机构类别"
							codeType="AKB023" size="18" colspan="1" />
							<td></td>
							<odin:select property="aka101" label="&nbsp;等级" codeType="AKA101"
							size="18" colspan="1" />
						<odin:select property="eae0201" label="&nbsp;险种"
							data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']  "
							size="18" colspan="1" />
							<td></td>
						<odin:numberEdit property="bxzjq" label="费用比对目录左截字符" size="8" value="0"/> 
						</tr>
						</table>
						</td>	
					</tr>
				
					
					
					
					
					
					
					
					<tr>
					<td colspan="4">
						<table>
							<tr>
						<odin:numberEdit property="sxyjq" label="费用上传目录右截字符" size="8" value="0"/> 
						<odin:numberEdit property="sxzjq" label="费用上传目录左截字符" size="8" value="0"/> 
						<odin:numberEdit property="bxyjq" label="费用比对目录右截字符" size="8" value="0"/> 
					
						</tr>
						</table>
						</td>
					</tr>   
<tr>
	<td colspan="1"><odin:button text="查询(<U>Q</U>)"
							handler="query1" /></td>
</tr>
				</table>
			</odin:groupBox>
    </td>
</tr>	
</table>
<odin:hidden property="aaz107" /> 
<odin:hidden property="akb020"/> 
<odin:hidden property="aac001"/>
 <odin:hidden property="aac003" />
  <odin:hidden property="aae135" /> 
  <odin:gridSelectColJs name="ake001" codeType="AKE001"></odin:gridSelectColJs>
  <odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
   <odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
    <odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
 	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
 
	<odin:buttonForToolBar text="" isLast="true" handler="expMyExcelML" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
		        
	</odin:toolBar>
 <odin:gridWithPagingTool property="grid1" autoFill="false" title="查询结果"  topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query"        
                         pageSize="100" width="768" height="380" rowDbClick="doDbClick" >                                                                                               
<odin:gridJsonDataModel>  
<odin:gridDataCol name="aac003"  /> 
<odin:gridDataCol name="eac001"  />  
<odin:gridDataCol name="aae044"  /> 
<odin:gridDataCol name="aac004"  /> 
<odin:gridDataCol name="nianling"  /> 

<odin:gridDataCol name="ake006"  />      
<odin:gridDataCol name="ake005"  />  
<odin:gridDataCol name="ake006s"  />    
 
 <odin:gridDataCol name="akc194"  />   
  <odin:gridDataCol name="aae030"  />  
   <odin:gridDataCol name="aae031"  />  
    <odin:gridDataCol name="akc264"  />  
     <odin:gridDataCol name="akb067"  />  
       <odin:gridDataCol name="sbzf"  /> 
       
           <odin:gridDataCol name="ake029"  /> 
           <odin:gridDataCol name="eae020"  /> 
            <odin:gridDataCol name="akc021"  /> 
             <odin:gridDataCol name="aae283"  />  
              <odin:gridDataCol name="aka063"  /> 
               <odin:gridDataCol name="aaz216"  /> 
<odin:gridDataCol name="ake005s"  isLast="true"/> 
                                                                                                                             
                                                                                                            
</odin:gridJsonDataModel>                                                                                                                                         
<odin:gridColumnModel>                                                                                                                                            
<odin:gridRowNumColumn />	
  <odin:gridColumn dataIndex="aac003"                         header="姓名"         width="80"  />   
  <odin:gridColumn dataIndex="eac001"                         header="社保编码"         width="80"  />  
  <odin:gridColumn dataIndex="aac004"                         header="性别"       codeType="AAC004"   editor="select"  width="40"  /> 
   <odin:gridColumn dataIndex="nianling"                         header="年龄"         width="40"  /> 

    <odin:gridColumn dataIndex="akc194"                         header="结算时间"         width="80"  /> 
    <odin:gridColumn  header="开始时间"  dataIndex="aae030" width="75"/>
    <odin:gridColumn  header="结算次序号"  hidden="true" dataIndex="aae283" width="75"/>
    <odin:gridColumn  header="费用类别"  hidden="true" dataIndex="aka063" width="75"/>
    <odin:gridColumn  header="结算ID"  hidden="true" dataIndex="aaz216" width="75"/>
       <odin:gridColumn  header="结束时间"  dataIndex="aae031" width="75"/>
     <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="70"/>
   <odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020" editor="select" width="60"/>
   <odin:gridColumn  header="待遇类别"  codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
    <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="120" isLast="true"/>
                                                                                                                                                                                   
</odin:gridColumnModel>                                                                                                                                           
<odin:gridJsonData>                                                                                                                                               
        {data:[]}                                                                                                                                                 
</odin:gridJsonData>		                                                                                                                                          
</odin:gridWithPagingTool>               
  
  
  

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
		 document.all.ake010bg.value=sysdate;	
		 document.all.ake010ed.value=sysdate;	
		 
	}); 
 
	</script>
</body>
</html>
<tags:SysParam/>

