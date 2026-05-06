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

<script type="text/javascript" src="medpersonalmonitor.js"></script>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%" >
<tr>
  <td><odin:groupBox title="输入查询条件">
				<table border="0" id="table1" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<tags:BasicPeopleInfoSimple inputWidth="130" />


						<odin:textEdit property="aae030bg" label="开始时间" size="10" />

						<odin:textEdit property="aae030ed" label="结束时间" size="10" />

						<td colspan="3">
						<table>
							<tr>

								<odin:select property="aae044" hideTrigger="true"
									displayField="value" minChars="2" onchange="getInfo"
									onblur="oncle(this)"
									url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
									editor="true" tpl="odin.showSelCodeFtl" size="21"
									label="&nbsp;医院">
								</odin:select>
								<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
							</tr>
						</table>
						</td>


					</tr>
					<tr>
						<odin:select property="eae0201" label="&nbsp;险种"
							data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']  "
							size="18" colspan="1" />
						<odin:textEdit property="cs" label="次数" size="10" />
						<odin:textEdit property="ydgy" label="药店购药次数" size="10" />
						<td colspan="3">
						<table>
							<tr>
								<odin:textEdit property="zje" label="&nbsp;总金额   " size="10" />
								<odin:textEdit property="grzh" label="个人帐户" size="10" />
							</tr>
						</table>
						</td>


					</tr>
					<tr>
						<odin:select property="aka101" label="&nbsp;等级" codeType="AKA101"
							size="18" colspan="1" />

						<odin:textEdit property="tcjj" label="统筹基金" size='10' />
						<odin:textEdit property="ylbz" label="医疗补助" size='10' />
						<td colspan="3">
						<table>
							<tr>
								<odin:textEdit property="eyjj" label="二乙基金" size='10' />
								<odin:textEdit property="lmjj" label="劳模基金" size='10' />
							</tr>
						</table>
						</td>
					</tr>
					<tr>
						<odin:select property="akb023" label="&nbsp;定点机构类型"
							codeType="AKB023" size="18" colspan="1" />
						<odin:textEdit property="lxjj" label="离休基金" size='10' />
						<odin:textEdit property="zfei" label="自费       " size='10'
							colspan="2" />
						<td colspan="3">
						<table>
							<tr>
								<odin:textEdit property="zfu" label="&nbsp;&nbsp;自负&nbsp;&nbsp;"
									size='10' />
								<odin:textEdit property="xj" label="现金支付" size='10' />
							</tr>
						</table>
						</td>
					</tr>
					<tr>
						<odin:select property="akc021" label="&nbsp;人员类别"
							codeType="AKC021" size="18" colspan="1" />


						<odin:textEdit property="sbzf" label="社保支付" size='10' />
						<odin:textEdit property="bczf" label="补充支付" size='10' />

						<td colspan="3">
						<table>
							<tr>
								<odin:textEdit property="gycsb" label="购药次比" size='10' />
								<odin:textEdit property="ydgyje" label="购药金额" size='10' />
							</tr>
						</table>
						</td>
					</tr>
					<tr>
						<odin:select property="aaa154" label="&nbsp;劳模类别"
							codeType="AAA154" size="18" colspan="1" />
						<odin:textEdit property="ydjeb" label="购药额比" size='10' />
					<td colspan="3"  >
						<table>
							<tr>
					 <odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'] ,['3','门诊规定病'],['4','家庭病床']"  label="业务类型"   colspan="2"  size="10"></odin:select>
							</tr>

						</table>
						
						</td>
						<td colspan="4" align="right">

						<table>
							<tr>
								<td colspan="4" align="right"><odin:button
									text="查询(<U>Q</U>)" handler="query" /></td>
							</tr>
						</table>
						</td>
			</tr>
				<table>	<td colspan="6" align="left">			
 				<tags:BasicCorpInfoSimple dispWidth="500" selectSuccess="getUnitsInsureInfo" />
				</table>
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
 
	<odin:buttonForToolBar text="导出报销明细EXCEL" isLast="true" handler="expMyExcelML" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
		        
	</odin:toolBar>
 <odin:gridWithPagingTool property="grihd1" autoFill="false" title="已结算就诊信息"  topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query"        
                         pageSize="100" width="768" height="320"  >                                                                                               
<odin:gridJsonDataModel>                                                                                                                                          
 <odin:gridDataCol name="eac001"   />                                                                                                                             
 <odin:gridDataCol name="aac003"   />                                                                                                                             
  <odin:gridDataCol name="aae135"   />                                                                                                                            
 <odin:gridDataCol name="zje"   />                                                                                                                                
<odin:gridDataCol name="grzh"  />                                                                                                                                 
<odin:gridDataCol name="tcjj"  />                                                                                                                                 
<odin:gridDataCol name="ylbz"  />                                                                                                                                 
<odin:gridDataCol name="eyjj"  />                                                                                                                                 
<odin:gridDataCol name="lmjj"  />                                                                                                                                 
<odin:gridDataCol name="lxjj"  />                                                                                                                                 
<odin:gridDataCol name="zfei"  />                                                                                                                                 
<odin:gridDataCol name="zfu"   />                                                                                                                                 
<odin:gridDataCol name="xj"    />                                                                                                                                 
<odin:gridDataCol name="sbzf"  />                                                                                                                                 
<odin:gridDataCol name="bczf"  />                                                                                                                                 
<odin:gridDataCol name="cs"    />                                                                                                                                 
<odin:gridDataCol name="ydgy"  />                                                                                                                                 
<odin:gridDataCol name="gycsb" />                                                                                                                                 
<odin:gridDataCol name="ydgyje"/>                                                                                                                                 
<odin:gridDataCol name="ydjeb" isLast="true"  />                                                                                                                  
</odin:gridJsonDataModel>                                                                                                                                         
<odin:gridColumnModel>                                                                                                                                            
<odin:gridRowNumColumn />	                                                                                                                                        
<odin:gridColumn dataIndex="eac001"                          header="社保编码"     edited="true" editor="text"         width="70"  />                             
<odin:gridColumn dataIndex="aac003"                          header="姓名"           width="70"  />                                                               
<odin:gridColumn dataIndex="aae135"                          header="身份证号"           width="120"  />                                                          
                                                                                                                                                                  
<odin:gridColumn dataIndex="zje"                          header="总费用"           width="60"  />                                                                
<odin:gridColumn dataIndex="grzh"                         header="个人帐户"         width="60"  />                                                                
<odin:gridColumn dataIndex="tcjj"                         header="统筹基金"         width="60"  />                                                                
<odin:gridColumn dataIndex="ylbz"                         header="医疗补助"         width="60"  />                                                                
<odin:gridColumn dataIndex="eyjj"                         header="二乙基金"         width="60"  />                                                                
<odin:gridColumn dataIndex="lmjj"                         header="劳模基金"         width="60"  />                                                                
<odin:gridColumn dataIndex="lxjj"                         header="离休基金"         width="60"  />                                                                
<odin:gridColumn dataIndex="zfei"                         header="自费现金"         width="60"  />                                                                
<odin:gridColumn dataIndex="zfu"                          header="自负现金"         width="60"  />                                                                
<odin:gridColumn dataIndex="xj"                           header="现金支付"         width="60"  />                                                                
<odin:gridColumn dataIndex="sbzf"                         header="社保支付"         width="60"  />                                                                
<odin:gridColumn dataIndex="bczf"                         header="补充支付"         width="60"  />                                                                
<odin:gridColumn dataIndex="cs"                           header="就医次数"         width="60"  />                                                                
<odin:gridColumn dataIndex="ydgy"                         header="药店购药次数"     width="60"  />                                                                
<odin:gridColumn dataIndex="gycsb"                        header="药店购药次数比例"  width="80"  />                                                               
<odin:gridColumn dataIndex="ydgyje"                       header="药店购药金额"     width="80"  />                                                                
<odin:gridColumn dataIndex="ydjeb"                        header="药店购药金额比例"   width="100" isLast="true"  />                                               
                                                                                                                                                                  
                                                                                                                                                                  
                                                                                                                                                                  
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

	</script>
	<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.aae030bg.value="2010-01-01";
		 document.all.aae030ed.value=sysdate;
	});
</script>
</body>
</html>
<tags:SysParam/>

