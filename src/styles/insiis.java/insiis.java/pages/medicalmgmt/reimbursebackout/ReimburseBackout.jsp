<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>报销审核回退</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimbursebackout/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="findExpMasterStub.js"></script>
<script type="text/javascript" src="ReimburseBackout.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text=""/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%" >

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <tags:BasicPeopleInfoSimple />
			     <odin:textEdit property="aac003" label="姓名" readonly="true" size="20"></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号码" readonly="true" size="20"></odin:textEdit>			 
			   </tr>
			   <tr>
			     <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('15','18','21','16','17','23','25','24')" width="145"/> 
			     <odin:textIconEdit property="akb020" label="就诊医院" iconClick="openHospitalInfoCommonQuery"  size="17" />
			     <odin:textEdit property="akc190" label="就诊号" size="20"/>
			   </tr>
			   	<tr>
			   	 <odin:hidden property="aaz107"/>
                 <td colspan="3">
					<table>
						<tr>
							<odin:dateEdit property="ake010_str" label="结算时间段" size="10" onchange="startDate(this)" />
							<td nowrap>—</td>
							<odin:dateEdit property="ake010_end" size="10" onchange="endDate(this)" />
						</tr>		
					</table>
				</td>	     		
                 <td width="330" align="right" colspan="3"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
               </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

		<odin:editgrid property="grid1" autoFill="false" title="报销费用信息" width="760" height="300" rowDbClick="getOpsenoInfo">
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />  
		  <odin:gridDataCol name="akc190" />
		  <odin:gridDataCol name="ekc005" />
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031" />
		  <odin:gridDataCol name="EKC053" type="float" />
		  <odin:gridDataCol name="AKC228" type="float" />
		  <odin:gridDataCol name="EKC058" type="float" /> 
		  <odin:gridDataCol name="EKC060" type="float" /> 
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aaz216" />
		  <odin:gridDataCol name="opseno" />
		  <odin:gridDataCol name="EKC054" type="float" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="选择" width="50" dataIndex="check" editor="checkbox" edited="true"/> 
		  <odin:gridColumn  id="yes" header="社保编号"  dataIndex="eac001" width="80"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
		  <odin:gridColumn  header="就诊号" dataIndex="akc190" width="80"/>
		  <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="80"/>
		  <odin:gridColumn  header="就诊开始时间"  dataIndex="aae030" width="80"/>
		  <odin:gridColumn  header="就诊结束时间"  dataIndex="aae031" width="80"/>
		  <odin:gridColumn  header="总费用"  dataIndex="akb081" width="80"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="80"/>
		  <odin:gridColumn  header="自费金额"  dataIndex="ake051" width="80"/>
		  <odin:gridColumn  header="个人自负"  dataIndex="akb067" width="80"/>
		  <odin:gridColumn  hidden="true" header="人员医疗就诊ID" dataIndex="aaz217"/>
		  <odin:gridColumn  hidden="true" header="人员医疗结算ID" dataIndex="aaz216"/>
		  <odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
		  <odin:gridColumn  header="报销金额" dataIndex="elc007"  width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
	 		{
	        	data:[]
	    	}				
		</odin:gridJsonData>		
		</odin:editgrid>
 <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>   
    <td width="40"><odin:button property="shbtg" text="确定回退(<U>S</U>)" handler ="save" /></td> 
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
	});
</script>
</odin:base>
</body>
</html>

