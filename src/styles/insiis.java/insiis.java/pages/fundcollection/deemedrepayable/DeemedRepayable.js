

//////////////获取单位相关人员信息///////////////
	function getOrgInfo(response){
		var aaz001=response.data.aaz001;
		if(aaz001!="")
	 		getOrgPerson(aaz001,0,getOrgPersonSuccess,null);
	}
	
	var rs;//根据单位查询的人员信息
	function getOrgPersonSuccess(response)
	{
		rs=response;
		if(document.all.port.checked==false)
  			fillgrid();
	}
	
	function fillgrid()
	{
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(rs.data.length);
  		var aic001=0;
  		var aae020=0;
		if(rs.data.length>0&&rs!=null)
  		{
	  		for(var i=0;i<rs.data.length;i++){
	  			grid1Data[i]=new Ext.data.Record({});
	  			grid1Data[i].data.check = false;
	  			//grid1Data[i].data.aaz157 = rs.data[i].aaz157;
	  			grid1Data[i].data.aaz159 = rs.data[i].aaz159;
	  			grid1Data[i].data.aac001 = rs.data[i].aac001;
	  			grid1Data[i].data.eac001 = rs.data[i].eac001;
	  			grid1Data[i].data.aac003 = rs.data[i].aac003;
	  			grid1Data[i].data.aaa029 = rs.data[i].aaa029;
	  			grid1Data[i].data.aae135 = rs.data[i].aae135;
	  			grid1Data[i].data.aac007 = rs.data[i].aac007;
	  			grid1Data[i].data.aic001 = rs.data[i].aic001;
	  			aic001+=grid1Data[i].data.aic001;
	  			grid1Data[i].data.aae020 = 0;
	  			aae020+=grid1Data[i].data.aae020;
	  		}
  		}
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  		document.all.aic001.value=aic001;
  		document.all.aae020.value=aae020;
	}
	function changeflag()
	{
		document.all.aic001.value=0;
		document.all.aae020.value=0;
		var aaz001=document.all.aaz001.value;
		if(aaz001==''||aaz001==null)
		{
			alert('请先选择单位');
   			document.all.port.checked=true;
			return false;
		}
		if(document.all.port.checked==false)
			fillgrid();
		else
			excuteExcel();
			
	}
//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
		var rs=OrgIntelligentSearch();
		if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!="")
			getOrgInfo(rs);
	}
	function save()
	{
		odin.ext.getCmp('grid1').stopEditing();
    	odin.getGridJsonData("grid1");
    	odin.submit(DeemedRepayableForm,sucful,null);
	}
	function sucful()
	{
		alert("保存成功");
		clear();
		return false;
	}
	function clear()
	{
		odin.reset();
	}
	///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		var eaa035 = null;
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			eaa035 = '1';
		}else{
			eaa035 = '2';
		}
		var f="aaa102='"+eaa035+"'";
		odin.loadDataForSelectStore('eaa035',"EAA035",null,f,null);
		odin.setSelectValue('eaa035',eaa035);
	}
	function changeAll(gridname,dataIndex)
	{
		var aic001 = document.all.aic001.value;
		if(IsNumeric(aic001)==false)
		{
			alert("视同缴费年限为数字");
			return false;
		}
		aic001=aic001.replace(/\s/g, "");//去掉所有空格及"-"
		var data = odin.ext.getCmp(gridname).store.data;
		var aic001=0;
		var aae020=0;
		for(var i=0;i<data.length;i++)
		{
			if(data.itemAt(i).get('check')==true)
			{
				aic001+=data.itemAt(i).get('aic001');
				aae020+=data.itemAt(i).get('aae020');
			}
			else
			{
				aic001+=0;
				aae020+=0;
			}
		}
		document.all.aic001.value = aic001;
		document.all.aae020.value = aae020;
	}
	function change(row,col,dataIndex,gridname)
	{
		var aic001 = document.all.aic001.value;
		var aae020 = document.all.aae020.value;
		var data = odin.ext.getCmp(gridname).store.data;
		if(data.itemAt(row).get('check')==true)
		{
			aic001=parseInt(aic001)+data.itemAt(row).get('aic001');
			aae020=parseInt(aae020)+data.itemAt(row).get('aae020');
		}
		else
			{
			aic001=parseInt(aic001)-data.itemAt(row).get('aic001');
			aae020=parseInt(aae020)-data.itemAt(row).get('aae020');
		}
		document.all.aic001.value = aic001;
		document.all.aae020.value = aae020;
	}
	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum){ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
	function change2(e)
	{
		var field = e.field;//变更列列名
        var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        var record = e.record;
        //alert(value);
        //record.get('check');获取所操作记录的某一属性值
        var aic001=document.all.aic001.value;
        var aae020=document.all.aae020.value;
        if(originalValue!=value)
        {
        	record.set('check',true);
	        if(field=='aic001')
	        {
	        	aic001=parseInt(aic001)+value-originalValue;
	        	document.all.aic001.value=aic001;
	        }
	        if(field=='aae020')
	        {
	        	aae020=parseInt(aae020)+value-originalValue;
	        	document.all.aae020.value=aae020;
	        }
        }
	}
	///盘片导入
	 function  excuteExcel(){
	 	document.all.port.checked=true;
	 	var aaz001=document.all.aaz001.value;
     	if(aaz001==null||aaz001==''){
     		alert("请先查询单位！");
     		return false;
     	}
		var gridData=readExcel("5");
 		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array();
  		var k=0;
  		var aic001=0;
  		var aae020=0;
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	            var eac001=gridData[i][0];//手册号
	            var aac003=gridData[i][1];//姓名
	            var aae135=gridData[i][2];//身份证
	            //alert("手册号:"+eac001+"-"+"姓名:"+aac003+"-"+"身份证:"+aae135);
	            for(var j=0;j<rs.data.length;j++)
	            {
	            	if(rs.data[j].aac003==aac003&&rs.data[j].aae135==aae135)
	            	{
			  			grid1Data[k] = new Ext.data.Record({});
			            grid1Data[k].data.check = true;
			  			//grid1Data[k].data.aaz157 = rs.data[i].aaz157;
			  			grid1Data[k].data.aaz159 = rs.data[i].aaz159;
	  					grid1Data[k].data.aac001 = rs.data[i].aac001;
	            		grid1Data[k].data.eac001 = rs.data[i].eac001;
	  					grid1Data[k].data.aac003 = rs.data[i].aac003;
	  					grid1Data[k].data.aaa029 = rs.data[i].aaa029;
	  					grid1Data[k].data.aae135 = rs.data[i].aae135;
	  					grid1Data[k].data.aac007 = rs.data[i].aac007;
			  			grid1Data[k].data.aic001 = gridData[i][3];//缴费年限
			  			grid1Data[k].data.aae020 = gridData[i][4];//补缴金额
			  			aic001+=grid1Data[k].data.aic001;
			  			aae020+=grid1Data[k].data.aae020;
	            		k++;
			  			break;
	            	}
	            }
	  		}
	  		grid1Store.removeAll();
	  		grid1Store.add(grid1Data); 
        }
        document.all.aic001.value = aic001;
        document.all.aae020.value = aae020;
	 }
	
	function doRemoveAll(){
	odin.doFilterGridCueData(Ext.getCmp('grid1'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('grid1'));
	}
	
	
	
	
	
	
	
	

