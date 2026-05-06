<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<table width="100%" >     
	<tr>
		<td>
			<div id="div_grid1"></div>
	    </td>
		<td margin="0" valign="top" align="left" width="100%">
			<table align="left" cellpadding="0" cellspacing="0" width="100%">
			    <tr>
			        <td margin="0" valign="top"  width="100%">
						<odin:groupBox title="人员基础信息">	
							<table border="0" cellpadding="0" cellspacing="0" align="center" width="100%" >
								<tr>
									<odin:textIconEdit property="eac012" label="社保编码" disabled="true" size="10"></odin:textIconEdit>
									<odin:textEdit property="aac002" label="身份证号码" disabled="true" size="10"></odin:textEdit>
									<odin:textEdit property="aac003" label="姓名" disabled="true" size="10"></odin:textEdit>
								</tr>
								<tr>
									<odin:dateEdit property="aac006" label="出生日期" disabled="true" size="10"></odin:dateEdit>
									<odin:select property="ekc002" label="医保类型" disabled="true" data="['01','在职公务员'],['02','退休公务员'],['03','在职企业'],['04','退休企业'],['05','离休'],['06','二乙']" size="10"></odin:select>
								</tr>
							</table>
						</odin:groupBox>
			        </td>
			    </tr>     
				<tr>
					<td>
						<odin:groupBox title="变动信息">
							<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
							   <odin:tabLayOut />
							   <tr>
							     <odin:textIconEdit property="a1_" label="单位编号"  disabled="true" size="10"/>  
								 <odin:textEdit property="a2_" size="75"  disabled="true" colspan="4" />
							   </tr>							   
							   <tr>
							     <odin:select property="a1" label="变动类型" data="['00', '职工登记'],['01', '职工新增']" size="10" disabled="true" />  
								 <odin:select property="a2" label="变动原因" width="144" data="['0001', '职工新增'],['0002', '职工异地转入'],['0003', '供养新增']" disabled="true" size="10"/>
								 <odin:dateEdit property="a3" label="变动年月"  disabled="true" size="10"/>
							   </tr>			   
							   <tr>
							     <odin:dateEdit property="a4" label="受理日期" disabled="true" size="10"/> 
								 <odin:textEdit property="a4_" label="变动备注" size="" colspan="4" disabled="true"/> 
							   </tr>   		   
							</table>
						</odin:groupBox>						
						<odin:groupBox title="业务信息">
							<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
							   <odin:tabLayOut />
							   <tr>
							     <odin:select property="a5" size="10" label="用工性质" data="['1', '原固定职工'],['2', '城镇合同制职工']" disabled="true" width="144"/>  
								 <odin:select property="a6" size="10" label="特殊工种" data="['0', '非特殊工种'],['1', '井下'],['2', '有毒']"  disabled="true"/>
								 <odin:dateEdit property="a7" label="特殊工种月数" size="10" disabled="true"/>
							   </tr>	
							   <tr>
							     <odin:select property="a8" size="10" label="折算年限" data="['00', '职工登记'],['01', '职工新增']"  disabled="true"/>  
								 <odin:select property="a9" size="10" label="军转级别" data="['0001', '职工新增'],['0002', '职工异地转入'],['0003', '供养新增']" disabled="true"/>
								 <odin:dateEdit property="a10" label="军龄" size="10" disabled="true"/>
							   </tr>
							   <tr>
							     <odin:select property="a11" size="10" label="特殊类型" data="['01', '正常人员'],['02', '养老、医保不随单位缴费']" disabled="true" />  
								 <odin:select property="a12" size="10" label="荣誉级别" data="['0', '无'],['1', '建国前老工人'],['2', '国家劳模']" disabled="true" />
								 <odin:dateEdit property="a13" label="荣誉时间" size="10" disabled="true"/>
							   </tr>
							   <tr>
							     <odin:select property="a14" size="10" label="医保类型" data="['10', '不参加'],['11', '在职公务员'],['12', '在职非公务员']" disabled="true" />  
								 <odin:textEdit property="a15" size="10" label="申报基数"  disabled="true"/>
								 <td><odin:checkbox property="a16"  label="经办机构自收" disabled="true"/></td>
							   </tr>			   			   		   
							   <tr>
								 <odin:textEdit property="a17" label="档案备注" size="" colspan="6" disabled="true"/> 
							   </tr>   		   
							</table>
						</odin:groupBox>	                  			
					</td>	
				</tr>
				<tr>
				    <td>
						<odin:tab id="tab" width="603">
						   <odin:tabModel>
						       <odin:tabItem title="补缴信息" id="tab1"></odin:tabItem>
						       <odin:tabItem title="黑名单信息" id="tab2" isLast="true"></odin:tabItem>
						   </odin:tabModel>
						   <odin:tabCont itemIndex="tab1">
                               <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
                           </odin:tabCont> 
                           <odin:tabCont itemIndex="tab2">
                               <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
                           </odin:tabCont> 
						</odin:tab> 				    
				    </td>
				</tr>
				<tr>
				    <td>
						<table border="0" id="myform3" align="" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						    <td width="460"></td>
						    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp审核&nbsp" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
						   </tr>
						</table>	    
				    </td>
				</tr>				
			</table>		
	    </td>
	</tr>
</table> 
 
 
<odin:gridWithCheckBox property="grid1" title="人员信息" applyTo="div_grid1" width="160" height="536">
			<odin:gridDataModel>
			  <!--odin:gridDataCol name="checkflag" />   -->  
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <!--  odin:gridColumn  id="yes" header="审核" width="20" dataIndex="checkflag" />-->
			  <odin:gridColumn  header="社保编码" width="80" dataIndex="eac012" />
			  <odin:gridColumn  header="姓名" width="80" dataIndex="aac003" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			        ['001','张三'],
			        ['002','李四'],
			        ['003','王五'],
			        ['004','张三丰'],
			        ['005','乔丰'],
			        ['006','段玉'],
			        ['007','虚竹'],
			        ['008','西门吹雪'],
			        ['009','小李飞刀']
			</odin:griddata>		
</odin:gridWithCheckBox>

<odin:grid property="grid2" counting="true" grouping="true" groupCol="eighth"  applyTo="gridDiv_grid2" width="600" height="100">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth" type="float"/>
  <odin:gridDataCol name="fifth" type="float"/>
  <odin:gridDataCol name="sixth"/>
  <odin:gridDataCol name="seventh"/>
  <odin:gridDataCol name="eighth" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  id="yes" header="险种" width="80" dataIndex="first" />
  <odin:gridColumn  header="开始年月"  width="80"  dataIndex="second" />
  <odin:gridColumn  header="结束年月" width="80"   dataIndex="third" />
  <odin:gridColumn  header="单位缴费" width="80"  countType="sum" dataIndex="fourth" />
  <odin:gridColumn  header="个人缴费" width="80"  countType="sum" dataIndex="fifth"/>
  <odin:gridColumn  header="单位划帐" width="80"  dataIndex="sixth"/>
  <odin:gridColumn  header="个人划帐" width="80"  dataIndex="seventh"/>
  <odin:gridColumn  header="" width="1"  dataIndex="eighth" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['养老金','200705','200712',80,20,'80','20'],
        ['医疗保险','200705','200712',40,10,'30','10']
</odin:griddata>		
</odin:grid>


<odin:grid property="grid3"  applyTo="gridDiv_grid3" width="600" height="100">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth"/>
  <odin:gridDataCol name="sixth" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  id="yes" header="黑名单类型" width="80" dataIndex="first" />
  <odin:gridColumn  header="开始时间"  width="80"  dataIndex="second" />
  <odin:gridColumn  header="结束时间" width="80"   dataIndex="third" />
  <odin:gridColumn  header="添加时间" width="80"  dataIndex="fourth" />
  <odin:gridColumn  header="取消时间" width="80"  dataIndex="fifth"/>
  <odin:gridColumn  header="标记" width="80"  dataIndex="sixth" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['冻结','2007-05-15','2007-05-31','2007-05-15','2007-05-31','新增']
</odin:griddata>		
</odin:grid>
</odin:base>
</body>
</html>

