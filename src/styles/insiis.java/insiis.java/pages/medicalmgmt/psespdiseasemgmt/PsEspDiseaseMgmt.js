	function getInfo1(){
		var edcDTO = {};
		edcDTO.aac001=document.all.aac001.value;
		edcDTO.aka035=document.all.aka035.value;
		getInfo(edcDTO,getInfoSuccess,null);
		
  	}
  	
	function getInfoSuccess(response){
  		/*var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length); 		
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.ake002=(response.data[i])[0];
  			grid1Data[i].data.eke070=(response.data[i])[1];
  			grid1Data[i].data.aae030=(response.data[i])[2];
  			grid1Data[i].data.aae031=(response.data[i])[3];
  			grid1Data[i].data.aka057=(response.data[i])[4];	
  			grid1Data[i].data.aka053=(response.data[i])[5];	
  			grid1Data[i].data.eke006=(response.data[i])[6];
  			grid1Data[i].data.aae100=(response.data[i])[7];
  			grid1Data[i].data.aaz254=(response.data[i])[8];
  			grid1Data[i].data.aka035=document.all.aka035.value;
  		}		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);*/
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.queryList_yp.length+response.data.queryList_zl.length);
  		var k=0; 
  		for(var i=0,j=0;i<response.data.queryList_yp.length+response.data.queryList_zl.length;i++,j++){
  	  		grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;	
			if(j < response.data.queryList_yp.length){
				grid1Data[i].data.ake002=(response.data.queryList_yp[j])[0];
				grid1Data[i].data.eke070=(response.data.queryList_yp[j])[1];
				grid1Data[i].data.aae030=(response.data.queryList_yp[j])[2];
				grid1Data[i].data.aae031=(response.data.queryList_yp[j])[3];
				grid1Data[i].data.aka057=(response.data.queryList_yp[j])[4];
				grid1Data[i].data.aka053=(response.data.queryList_yp[j])[5];
				grid1Data[i].data.eke006=(response.data.queryList_yp[j])[6];
				grid1Data[i].data.aae100=(response.data.queryList_yp[j])[7];
				grid1Data[i].data.ekz016=(response.data.queryList_yp[j])[8];
				grid1Data[i].data.aka035=document.all.aka035.value;
			
			}
			if(k <response.data.queryList_zl.length && j>=response.data.queryList_yp.length){
				grid1Data[i].data.ake002=(response.data.queryList_zl[k])[0];
				grid1Data[i].data.eke070=(response.data.queryList_zl[k])[1];
				grid1Data[i].data.aae030=(response.data.queryList_zl[k])[2];
				grid1Data[i].data.aae031=(response.data.queryList_zl[k])[3];
				grid1Data[i].data.aka057=(response.data.queryList_zl[k])[4];
				grid1Data[i].data.aka053=(response.data.queryList_zl[k])[5];
				grid1Data[i].data.eke006=(response.data.queryList_zl[k])[6];
				grid1Data[i].data.aae100=(response.data.queryList_zl[k])[7];
				grid1Data[i].data.ekz016=(response.data.queryList_zl[k])[8];
				grid1Data[i].data.aka035=document.all.aka035.value;
				k++;		
			}
				//alert(k+"$"+response.data.queryList_zl.length+"$"+j++);		
  		}		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
  	 
 	function query1(){
 		if(document.all.aac001.value=="")
	  	   {
	  	      alert("请先选择人员再进行维护");
	  	      return false;   
	  	   }
 		if(document.all.aka035.value=="")
	  	   {
	  	      alert("请先选择特殊病种再进行维护");
	  	      return false;   
	  	   }
 		if(document.all.ake003.value=="")
	  	   {
	  	      alert("目录类别不能为空");
	  	      return false;   
	  	   }
	  	   if(document.all.aka020.value=="")
	  	   {
	  	      alert("拼音简码不能为空");
	  	      return false;   
	  	   }
	  	if(document.all.aka032.checked)	{
			document.all.flag.value="1";
		}else{
			document.all.flag.value="0";
		}
		var edcDTO = {};
		edcDTO.aka035=document.all.aka035.value;
		edcDTO.ake003=document.all.ake003.value;
		edcDTO.ake001=document.all.ake001.value;
		edcDTO.ake002=document.all.ake002.value;
		edcDTO.aka020=document.all.aka020.value;
		edcDTO.aka021=document.all.aka021.value;
		edcDTO.aac001=document.all.aac001.value;
		edcDTO.flag=document.all.flag.value;
		queryInfo(edcDTO,queryInfoSuccess,null);	
  	}
  	
	function queryInfoSuccess(response){
  		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array(response.data.queryList_yp.length+response.data.queryList_zl.length);
  		var k=0; 
  		for(var i=0,j=0;i<response.data.queryList_yp.length+response.data.queryList_zl.length;i++,j++){
  	  		grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.change=false;	
			if(j < response.data.queryList_yp.length){
				grid2Data[i].data.ake003=(response.data.queryList_yp[j])[0];
				grid2Data[i].data.ake001=(response.data.queryList_yp[j])[1];
				grid2Data[i].data.ake002=(response.data.queryList_yp[j])[2];
				grid2Data[i].data.aka052=(response.data.queryList_yp[j])[3];
				grid2Data[i].data.aka065=(response.data.queryList_yp[j])[4];
				grid2Data[i].data.aae100=(response.data.queryList_yp[j])[5];
				grid2Data[i].data.aka057=(response.data.queryList_yp[j])[6];
				grid2Data[i].data.aka053=(response.data.queryList_yp[j])[7];
				grid2Data[i].data.eke006=(response.data.queryList_yp[j])[8];
				grid2Data[i].data.aaz231=(response.data.queryList_yp[j])[9];
				grid2Data[i].data.aae030=(response.data.queryList_yp[j])[10];
				grid2Data[i].data.aae031=(response.data.queryList_yp[j])[11];			
			}
			if(k <response.data.queryList_zl.length && j>=response.data.queryList_yp.length){
				grid2Data[i].data.ake003=(response.data.queryList_zl[k])[0];
				grid2Data[i].data.ake001=(response.data.queryList_zl[k])[1];
				grid2Data[i].data.ake002=(response.data.queryList_zl[k])[2];
				grid2Data[i].data.aka052=(response.data.queryList_zl[k])[3];
				grid2Data[i].data.aka065=(response.data.queryList_zl[k])[4];
				grid2Data[i].data.aae100=(response.data.queryList_zl[k])[5];
				grid2Data[i].data.aka057=(response.data.queryList_zl[k])[6];
				grid2Data[i].data.aka053=(response.data.queryList_zl[k])[7];
				grid2Data[i].data.eke006=(response.data.queryList_zl[k])[8];
				grid2Data[i].data.aaz231=(response.data.queryList_zl[k])[9];	
				grid2Data[i].data.aae030=(response.data.queryList_zl[k])[10];
				grid2Data[i].data.aae031=(response.data.queryList_zl[k])[11];
				k++;		
			}
				//alert(k+"$"+response.data.queryList_zl.length+"$"+j++);		
  		}		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  	 }
  	 
  	 function save(){
  	 	if(document.all.aka035.value=="")
	  	   {
	  	      alert("请选择要添加项目的特殊病种");
	  	      return false;   
	  	   }
		document.all.biaoji.value="1";
		var store = odin.ext.getCmp('grid2').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('change')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid2");	
			odin.getGridJsonData("grid1"); 
            odin.submit(document.PsEspDiseaseMgmtForm1,doSuccess,null);  
		   } 
	}
	function doSuccess(){
  		alert("增加成功");
  		getInfo1();
  		query1();
  	}
  	
  	function update(){
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");	
			odin.getGridJsonData("grid2"); 
            odin.submit(document.PsEspDiseaseMgmtForm1,doSuccess1,null);  
		}    
	}
	function doSuccess1(){
  		alert("删除成功");
  		getInfo1();
  	}
  	
  	function doAdd1(){
  		if(document.all.aac001.value=="")
	  	   {
	  	      alert("请先选择人员再进行维护");
	  	      return false;   
	  	   }
  	 	if(document.all.aka035.value=="")
	  	   {
	  	      alert("请选择要添加项目的特殊病种");
	  	      return false;   
	  	   }
	  	var edcDTO = {};
		edcDTO.aka035=document.all.aka035.value;
		edcDTO.aac001=document.all.aac001.value;
		doAdd(edcDTO,doAddSuccess,null);
	}
	function doAddSuccess(){
  		alert("添加成功");
  		getInfo1();
  	}

