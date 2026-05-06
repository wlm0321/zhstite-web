<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="CountQueryStub.js"></script>
<script type="text/javascript" src="Search_personStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<script type="text/javascript" src="UnemploymentFind.js"></script>
<script type="text/javascript" src="searchStreetStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>';
</script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar  text="统计(<U>S</U>)" handler="count1" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="查询(<U>S</U>)"  isLast="true"  handler="query" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar> 
 <br><br> 
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
<table width="100%"> 
<tr>
  <td>
	  <odin:groupBox title="查询条件" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 	   
        <tr>
				<odin:dateEdit property="aae002" label="查询年月" required="true" format="Y-m"  onchange="doChangeDate(this)"/> 
 				<odin:select property="eab036" label="所属镇/街道" codeType="EAB036"  />   
 		 </tr>
 		 <tr>
				<odin:dateEdit property="eae007" label="待遇开始年月" format="Y-m"  onchange="doChangeDate(this)"/> 
 				<odin:dateEdit property="eae008" label="待遇终止年月" format="Y-m"  onchange="doChangeDate(this)"  />   
 		 </tr>            	
	   </table>
	   </odin:groupBox>
	   <odin:groupBox title="统计">
 	<table>
 	<odin:tabLayOut/>
 		<tr>
 		<td>
 		
 		</td>
		<td colspan="2"><table><tr>
			<odin:textEdit   property="count_1"   label="本次查询共"    readonly='true'/>
			<td style="font:12px">条记录</td>
		</tr></table></td>	 
		</tr>
	</table>
</odin:groupBox>


	   
	</td>
</tr>	
<odin:gridSelectColJs name="eab036" codeType="EAB036"></odin:gridSelectColJs>
</table>
			 <odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	
<odin:editgrid property="list"  title="人员信息" topBarId="myToolBar1"  forceNoScroll="true" width="775" height="440" autoFill="false">
<odin:gridDataModel>
  <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="ejc001"/>
  <odin:gridDataCol name="aae135"/>
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aab001_1"/>
  <odin:gridDataCol name="aab004_1"/>
  <odin:gridDataCol name="eae007"/>
  <odin:gridDataCol name="eae008"/>
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn/>
   <odin:gridColumn  header="姓名" width="60" dataIndex="aac003" />
   <odin:gridColumn  header="失业证号" width="90" dataIndex="ejc001" editor="text" edited="true"/>
  <odin:gridColumn  header="身份证" width="180" dataIndex="aae135" editor="text" edited="true"/>
  <odin:gridColumn  header="原单位编号" width="85" dataIndex="aab001" editor="text" edited="true"/>
  <odin:gridColumn  header="原单位名称" width="100" dataIndex="aab004" editor="text" edited="true" />
  <odin:gridColumn  header="现单位编号" width="85" dataIndex="aab001_1"  editor="text" edited="true"/>
  <odin:gridColumn  header="现单位名称" width="100" dataIndex="aab004_1" editor="text" edited="true"/>
  <odin:gridColumn  header="待遇开始年月" width="80" dataIndex="eae007" editor="text" edited="true"/>
  <odin:gridColumn  header="待遇终止年月" width="80" dataIndex="eae008" editor="text" edited="true"/>
  <odin:gridColumn  header="状态" dataIndex="aae013" width="75" isLast="true" editor="text" edited="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<script>
Ext.onReady(				
	function(){	
						var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>';				
						searchStreet(aae011,searchSuccess,Search_personfail);			
					}			       
	);
	 function searchSuccess(response){	
			         	  var aa=response.data;	         	  
			         	  if(aa!=null || aa!=''){//不为空的为街道用户		         	  		 
								filter="aaa102='"+aa+"'";
								odin.loadDataForSelectStore('eab036','EAB036',null,filter);
								odin.setSelectValue("eab036","");	
												
			       			 }		          
					}




	Ext.onReady(function(){
		document.all.aae002.value=SysParam.sysdate.format('Y-m'); //默认设置页面	
		//document.all.eae007.value=SysParam.sysdate.format('Y-m'); //默认设置页面	
	});	
</script>

</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

