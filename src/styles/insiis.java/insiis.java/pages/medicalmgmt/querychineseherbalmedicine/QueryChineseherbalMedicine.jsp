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
<title>已结算费用查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="QueryChineseherbalMedicine.js"></script>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%" >
<tr>
  <td><odin:groupBox title="输入查询条件">
				<table border="0" id="table1" align="center" width="100%"
					cellpadding="0" cellspacing="0">
						<tr>
								<odin:select property="aae044" hideTrigger="true"
									displayField="value" minChars="2" onchange="getInfo"
									onblur="oncle(this)"
									url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
									editor="true" tpl="odin.showSelCodeFtl" size="21"
									label="定点医疗机构">
								</odin:select>
								<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
								
						<td colspan="3"> 
					
						<table>
							<tr>
							<tr>			       
			              <odin:dateEdit property="ake010bg" label="结算时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			       
						</tr>
						</table>
						</td>
					</tr>
						
					<tr>
						<odin:select property="akb023" label="定点机构类别"
							codeType="AKB023" size="18" colspan="1" />
							<td></td>
							<td colspan="3"> 
						<table>
							<tr>
						<odin:textEdit property="zxml" label="中心目录" size='10' />
						<odin:textEdit property="ake001" label="中心ID" size='10' />
					<odin:textEdit property="ake006" label="医院目录" size="10" colspan="1" />
					<odin:textEdit property="ake005" label="医院ID" size="10" colspan="1" />
						</tr>
						</table>
						</td>
					
					</tr>
				
					<tr>
						<odin:select property="eae0201" label="&nbsp;险种"
							data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']  "
							size="18" colspan="1" />
						<td></td>
						<td colspan="3"> 
						<table>
							<tr>
								<odin:textEdit property="eke056" label="每贴味数≤" size="10" />
								<odin:textEdit property="aka068" label="单价≥" size="10" />
								<odin:textEdit property="aae019" label="每味中草药金额≥" size="10" />
							</tr>
						</table>
						</td>
					</tr>
					
					
					
					<tr>
					<odin:select property="aka101" label="&nbsp;等级" codeType="AKA101"
							size="18" colspan="1" />
						
<td></td>
						<td colspan="3">
						<table>
							<tr>
								<odin:textEdit property="zcyje" label="中草药金额≥" size='10' />
								<odin:textEdit property="akc226" label="数量≥" size='10' />
								<odin:textEdit property="djsl" label="单价*数量≥" size='10' />
							</tr>
						</table>
						</td>
					</tr>
					
					
					<tr>
						<odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102!='4'"  size="8" value="2"/>
					<td></td>
						<odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'] ,['3','门诊规定病'],['4','家庭病床']"  label="业务类型"   size="14"></odin:select>
						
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
 	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
 
	<odin:buttonForToolBar text="" isLast="true" handler="expMyExcelML" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
		        
	</odin:toolBar>
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
 <odin:gridWithPagingTool property="grihd1" autoFill="false" title="查询结果"  topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query"        
                         pageSize="100" width="768" height="320"  rowDbClick="getOpsenoInfo">  
                                                                                         
<odin:gridJsonDataModel>                                                                                                                                          
 <odin:gridDataCol name="eac001"   />                                                                                                                             
 <odin:gridDataCol name="aac003"   />                                                                                                                             
  <odin:gridDataCol name="aae135"   />                                                                                                                                                                                                                                                          
<odin:gridDataCol name="eae020"  />                                                                                                                                 
<odin:gridDataCol name="aae044"  />                                                                                                                                 
<odin:gridDataCol name="ake010"  />                                                                                                                                 
<odin:gridDataCol name="aae030"  />                                                                                                                                 
<odin:gridDataCol name="aae031"  />                                                                                                                                                                                                                                                              
<odin:gridDataCol name="akb067"    />                                                                                                                                 
<odin:gridDataCol name="sbzf"  />                                                                                                                                 
<odin:gridDataCol name="ake029"  />                                                                                                                                                                                                                                                              
<odin:gridDataCol name="aaz216"   />   
<odin:gridDataCol name="aac001" isLast="true"  />                                                                                                               
</odin:gridJsonDataModel>                                                                                                                                         
<odin:gridColumnModel>                                                                                                                                            
<odin:gridRowNumColumn />	                                                                                                                                        
<odin:gridColumn dataIndex="eac001"                          header="社保编码"     edited="true" editor="text"         width="70"  />                             
<odin:gridColumn dataIndex="aac003"                          header="姓名"           width="70"  />                                                               
<odin:gridColumn dataIndex="aae135"                          header="身份证号"           width="120"  />                                                                                                                                                                                                                         
<odin:gridColumn dataIndex="eae020"                          header="险种类型"          codeType="eae020"  width="60" editor="select"/>                                                                
<odin:gridColumn dataIndex="aae044"                         header="定点机构"         width="60"  />                                                                
<odin:gridColumn dataIndex="ake010"                         header="结算时间"         width="60"  />                                                                
<odin:gridColumn dataIndex="aae030"                         header="开始时间"         width="60"  />                                                                
<odin:gridColumn dataIndex="aae031"                         header="结束时间"         width="60"  />                                                                                                                              
<odin:gridColumn dataIndex="akb067"                           header="现金支付"         width="60"  />                                                                
<odin:gridColumn dataIndex="sbzf"                         header="社保支付"         width="60"  />                                                                
<odin:gridColumn dataIndex="ake029"                         header="补充支付"         width="60"  />                                                                                                                              
<odin:gridColumn dataIndex="aaz216"                        header="结算流水号"   /> 
<odin:gridColumn dataIndex="aac001"                        header="人员编码"   width="100" isLast="true"  />                                                 
                                                                                                                                                                  
                                                                                                                                                                  
                                                                                                                                                                  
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

