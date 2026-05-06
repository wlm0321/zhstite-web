var aac001;

function  finddeadInfo(){

	finddeadperson(aac001,finddeadpersonInfoSucc,doFail);
	
}

function finddeadpersonInfoSucc(response){
	if(response.data){
		odin.setSelectValue("eac044",response.data.eac044);
		document.all.eic008.value=response.data.eic008;  
		document.all.aae042.value=response.data.aae042; 
		document.all.eic005.value=response.data.eic008; 
		
		document.all.eic006.value=response.data.eic006; 
		document.all.eic007.value=response.data.eic007; 
		document.all.aic249.value=response.data.aic249;
		
		document.all.aic250.value=response.data.aic250; 
		document.all.eic015.value=response.data.eic015; 
		document.all.eac046.value=response.data.eac046;
		 
		document.all.aic251.value=response.data.aic251; 
		document.all.aae013.value=response.data.aae013; 			
		document.all.eac157.value=response.data.eac157; 
		
		
		
		
		
		odin.setSelectValue("aae145",response.data.aae145);
		
		document.all.eac014.value=response.data.eac014; 
		document.all.eac015.value=response.data.eac015; 
		document.all.eac016.value=response.data.eac016;
		
		odin.setSelectValue("eae021",response.data.eae021);

		document.all.aae133.value=response.data.aae133; 
		document.all.aae136.value=response.data.aae136; 
		
		odin.setSelectValue("aae008",response.data.aae008);
		
		document.all.aae010.value=response.data.aae010; 
		document.all.aae005.value=response.data.aae005; 
		
		
		document.all.eaz049.value=response.data.eaz049; 
		document.all.aae009.value=response.data.aae009; 
		
	}
	
}
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}


