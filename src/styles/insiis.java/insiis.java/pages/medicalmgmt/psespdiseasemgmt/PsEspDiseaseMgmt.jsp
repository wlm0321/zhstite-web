<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员特殊病对应目录库</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<script>
		      function doSave()
				  {
				      alert('按钮单击事件触发！');     
				  }
			  function checkRetrieAdminAudit(response)
			    {	
			    	var aac001;
			    	aac001=response.aac001;
			    	document.all.aac001.value=aac001;
			    	var aac003;
			    	aac003=response.aac003;
			    	document.all.aac003.value=aac003;
			    	if(aac001!=""){ 
						checkPeople(aac001,checkPeopleSuccess,null);
					}
			    }
			   function checkPeopleSuccess(response){
			        if(response.data.biaoji==-1){
			        	alert("此人不存在有效特殊病登记，不能维护！");
			        	odin.reset();		        	
			        }else{
			        	var oiDTO = {};
			        	oiDTO.aac001=document.all.aac001.value;
  						getAka035KeyAndValue(oiDTO,getAka035KeyAndValueSuccess,null); 
			        }
			   }
			   function getAka035KeyAndValueSuccess(response){
			       for(var i=0;i<response.data.length;i++){
			       odin.reSetSelectData('aka035',response.data);
				   odin.setSelectValue('aka035',response.data[i].value);  
				   }  
				   odin.setSelectValue('aka035',"");  
			    }
			   function qingKong()
				  {
				      odin.reset();     
				  }
</script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="doAddStub.js"></script>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script type="text/javascript" src="PsEspDiseaseMgmt.js"></script>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/psespdiseasemgmt/SaveAction.do?method=save" method="post">

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="导入特殊病目录库" isLast="true" handler="doAdd1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query1" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<table width="98%">

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="98%" cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   	<tr>  	
			   		<odin:select property="aka035" label="特殊病种名称" onchange="getInfo1()" width="145"/> 
			   		<odin:hidden property="aac001"/>
			        <odin:hidden property="aac003"/>
			   		<td></td>
			   		<td></td>
			   		<td></td>
			   		<td></td>
               </tr>			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<table width="98%" >     
	<tr>
		<td valign="top" align="left" width="50%">
			<table align="left" cellpadding="0" cellspacing="0" width="98%">
			    <tr>
			        <td>
			<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
			<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
				<odin:buttonForToolBar text="删除" isLast="true" handler="update" tooltip="删除行数据"></odin:buttonForToolBar>
			</odin:toolBar>
			<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar1" title="人员特殊病对应用药目录" width="380" height="400">
			<odin:gridJsonDataModel> 
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ekz016" />
				<odin:gridDataCol name="aka035" />
				<odin:gridDataCol name="eke070" /> 
				<odin:gridDataCol name="ake002" /> 
				<odin:gridDataCol name="aae030" /> 
				<odin:gridDataCol name="aae031" /> 
				<odin:gridDataCol name="aka057" /> 
				<odin:gridDataCol name="aka053" /> 
			    <odin:gridDataCol name="aae100" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true" width="30"/>
				<odin:gridColumn hidden="true" header="范围ID" width="100" dataIndex="ekz016"/>
				<odin:gridColumn hidden="true" header="病种编码" width="100" dataIndex="aka035"/>
			    <odin:gridColumn hidden="true" header="病种名称" width="100" dataIndex="eke070"/>
			    <odin:gridColumn  header="项目名称"  dataIndex="ake002" width="120"/>
			    <odin:gridColumn  header="开始日期"  dataIndex="aae030" width="80"/>
			    <odin:gridColumn  header="终止日期"  dataIndex="aae031" width="80"/>
			    <odin:gridColumn  header="自负比例"  dataIndex="aka057" width="80"/>
			    <odin:gridColumn  header="单处方自负比例"  dataIndex="aka053" width="80"/>
			    <odin:gridColumn  header="进口类自负比例"  dataIndex="eke006" width="80"/>
			    <odin:gridColumn  header="有效标志"  dataIndex="aae100" codeType="AAE100" editor="select" edited="false" width="60" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
			    {
			    	data:[]
			    }				
			</odin:gridJsonData>		
			</odin:editgrid>
					</td>
				</tr> 	
			</table>
	    </td>
		<td valign="top" align="left" width="50%">
			<table align="left" cellpadding="0" cellspacing="0" width="50">
			    <tr>
			        <td>
						<odin:groupBox title="查询条件" width="50">	
							<table border="0" cellpadding="0" cellspacing="0" align="center" width="50" >
								<tr>
									<odin:select property="ake003" label="目录类别" codeType="AKE003" size="17"></odin:select>
									<odin:textEdit property="ake001" label="项目编号" size="20"></odin:textEdit>																		
								</tr>
								<tr>
									<odin:textEdit property="ake002" label="项目名称" size="20"></odin:textEdit>
									<odin:textEdit property="aka020" label="拼音简码" size="20"></odin:textEdit>									
								</tr>
								<tr>
									<odin:textEdit property="aka021" label="五笔简码" size="20"></odin:textEdit>
									<td colspan="1"></td>
									<td nowrap="nowrap"><odin:checkbox property="aka032" label="限制类目录" /></td>
									<odin:hidden property="flag"/>
									<odin:hidden property="biaoji"/>
								</tr>
								<tr>
							        <td  colspan="3"></td>
							        <td  align="center" ><odin:button text="查询(<U>Q</U>)" handler ="query1" /></td>
							    </tr>
							</table>
						</odin:groupBox>
			        </td>
			    </tr>     
				<tr>
					<td>	
					
					
							<odin:gridSelectColJs name="ake003" codeType="AKE003"></odin:gridSelectColJs>
							<odin:gridSelectColJs name="aka065" codeType="AKA065"></odin:gridSelectColJs>
							<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
							<odin:toolBar property="myToolBar">
								<odin:fill></odin:fill>
								<odin:buttonForToolBar text="增加" isLast="true" handler="save" tooltip="增加数据"></odin:buttonForToolBar>
							</odin:toolBar>
							<odin:editgrid  property="grid2" topBarId="myToolBar" autoFill="false" title="药品诊疗列表" width="390" height="260">
							<odin:gridJsonDataModel >
							  <odin:gridDataCol name="change"/>
							  <odin:gridDataCol name="aaz231" />							  
							  <odin:gridDataCol name="ake003" />
							  <odin:gridDataCol name="ake001" />
							  <odin:gridDataCol name="ake002" />
							  <odin:gridDataCol name="aka052" />
							  <odin:gridDataCol name="aka065" /> 
							  <odin:gridDataCol name="aae030" />
							  <odin:gridDataCol name="aae031" /> 
							  <odin:gridDataCol name="aka057" /> 
							  <odin:gridDataCol name="aka053" /> 
							  <odin:gridDataCol name="eke006" />
							  <odin:gridDataCol name="aae100" isLast="true" />
							</odin:gridJsonDataModel>
							<odin:gridColumnModel>
							  <odin:gridRowNumColumn></odin:gridRowNumColumn>
							  <odin:gridColumn  dataIndex="change" gridName="grid2" header="selectall" editor="checkbox" edited="true" width="30"/>
							  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231" width="100"/>
							  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003" codeType="AKE003" editor="select" edited="false" width="80"/>
							  <odin:gridColumn hidden="true" header="项目编号" dataIndex="ake001" width="100"/>
							  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="120"/>
							  <odin:gridColumn hidden="true" header="单位" dataIndex="aka052" width="80"/>
							  <odin:gridColumn  header="收费类别" dataIndex="aka065" codeType="AKA065" editor="select" edited="false" width="80"/>
							  <odin:gridColumn  header="开始日期" dataIndex="aae030" width="80"/>
							  <odin:gridColumn  header="结束日期" dataIndex="aae031" width="80"/>
							  <odin:gridColumn  header="自负比例"  dataIndex="aka057" width="80"/>
						      <odin:gridColumn  header="单处方自负比例"  dataIndex="aka053" width="80"/>
						      <odin:gridColumn  header="进口类自负比例"  dataIndex="eke006" width="80"/>
							  <odin:gridColumn  header="有效标志"  dataIndex="aae100" codeType="AAE100" editor="select" edited="false" width="60" isLast="true"/>
							</odin:gridColumnModel>
							<odin:gridJsonData>
							    {
							    	data:[]
							    }				
							</odin:gridJsonData>		
							</odin:editgrid>                    			
					</td>	
				</tr>				
			</table>		
	    </td>
	</tr>
</table> 
</odin:form>
</odin:base>
</body>
</html>

